import org.eclipse.paho.client.mqttv3.*;
import java.sql.*;
import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyParkingBackend {
    private static final String BROKER = "tcp://broker.emqx.io:1883";
    private static final int HOURLY_RATE = 5000; // 5k/giờ

    public static void main(String[] args) throws MqttException {
        MqttClient client = new MqttClient(BROKER, MqttClient.generateClientId());
        
        client.setCallback(new MqttCallback() {
        @Override
        public void connectionLost(Throwable cause) {
            System.out.println("Mất kết nối MQTT: " + cause.getMessage());
        }

        @Override
        public void messageArrived(String topic, MqttMessage message) throws Exception {
            String uid = new String(message.getPayload());
        
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/parking_db", "root", "Chung2004@")) {
                if (topic.equals("/ptit/parking/check_in")) {
                    handleCheckIn(conn, client, uid);
                } 
               else if (topic.equals("/ptit/parking/check_out")) {
                    handleCheckOut(conn, client, uid);
            }
        }
    }

        @Override
        public void deliveryComplete(IMqttDeliveryToken token) {
           // Hàm này bắt buộc phải có để không lỗi, có thể để trống
    }
        });

        client.connect();
        client.subscribe("/ptit/parking/check_in");
        client.subscribe("/ptit/parking/check_out");
    }

    private static void handleCheckIn(Connection conn, MqttClient client, String uid) throws Exception {
    // 1. Kiểm tra UID có tồn tại trong danh sách hệ thống không
    String checkUserSql = "SELECT name FROM users WHERE uid = ? AND is_active = TRUE";
    
    try (PreparedStatement psCheck = conn.prepareStatement(checkUserSql)) {
        psCheck.setString(1, uid);
        ResultSet rs = psCheck.executeQuery();

        if (rs.next()) {
            // THẺ HỢP LỆ -> Cho phép vào và ghi nhật ký
            String name = rs.getString("name");
            System.out.println("Thẻ hợp lệ: " + name + ". Đang mở cổng...");

            String logSql = "INSERT INTO parking_log (uid, time_in, status) VALUES (?, NOW(), 1) " +
                            "ON DUPLICATE KEY UPDATE time_in = NOW(), status = 1";
            try (PreparedStatement psLog = conn.prepareStatement(logSql)) {
                psLog.setString(1, uid);
                psLog.executeUpdate();
            }

            // Gửi lệnh mở cổng cho ESP32
            client.publish("/ptit/servo", new MqttMessage("1".getBytes())); 
        } 
        else {
            // THẺ LẠ -> Từ chối
            System.out.println("CẢNH BÁO: Thẻ UID " + uid + " không có trong Database!");
            
            // Gửi phản hồi lỗi về ESP32 để hiện lên LCD
            client.publish("/ptit/parking/check_in/res", new MqttMessage("0".getBytes()));
        }
    }
}

    // XỬ LÝ XE RA: Tính thời gian và số tiền
    private static void handleCheckOut(Connection conn, MqttClient client, String uid) throws Exception {
        PreparedStatement ps = conn.prepareStatement("SELECT time_in FROM parking_log WHERE uid = ? AND status = 1");
        ps.setString(1, uid);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            LocalDateTime timeIn = rs.getTimestamp("time_in").toLocalDateTime();
            LocalDateTime timeOut = LocalDateTime.now();
            
            // Tính số giờ (Làm tròn lên: ví dụ 1h10p tính là 2h)
            long minutes = Duration.between(timeIn, timeOut).toMinutes();
            long hours = (long) Math.ceil(minutes / 60.0);
            if (hours == 0) hours = 1; // Tối thiểu 1 giờ

            long totalFee = hours * HOURLY_RATE;

            // Cập nhật trạng thái xe đã ra
            PreparedStatement update = conn.prepareStatement("UPDATE parking_log SET status = 0 WHERE uid = ?");
            update.setString(1, uid);
            update.executeUpdate();

            // Gửi lệnh cho ESP32
            client.publish("/ptit/servo", new MqttMessage("2".getBytes())); // Mở cổng ra
            client.publish("/ptit/parking/billing", new MqttMessage(String.valueOf(totalFee).getBytes())); // Hiện số tiền lên LCD
            
            System.out.println("Xe ra - UID: " + uid + " | Thời gian: " + minutes + " phút | Tiền: " + totalFee);
        } else {
            System.out.println("Lỗi: Xe chưa có dữ liệu vào!");
        }
    }
}