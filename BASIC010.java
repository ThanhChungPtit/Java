import java.util.Scanner;

public class BASIC010 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        if (var.hasNextInt()) {
            int t = var.nextInt();
            var.nextLine(); // Đọc bỏ dòng trống sau khi nhập số t

            for (int i = 0; i < t; i++) {
                String s = var.nextLine();
                char[] chars = s.toCharArray(); // Chuyển String thành mảng char
                
                int point = 0;
                if (chars.length % 2 == 1) {
                    point = 1;
                }

                // Thực hiện hoán vị trên mảng chars
                for (int j = point; j < chars.length - 1; j += 2) {
                    char tmp = chars[j];
                    chars[j] = chars[j + 1];
                    chars[j + 1] = tmp;
                }

                // In kết quả
                System.out.println(new String(chars));
            }
        }
    }
}