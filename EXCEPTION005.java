import java.util.Scanner;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) { super(message); }
}
class IllegalArgumentException extends Exception {
    public IllegalArgumentException() {} ;
}

class BankAccount {
    private double balance;
    public BankAccount(double balance) { this.balance = balance; }
    public void withdraw(double amount) throws InsufficientFundsException, IllegalArgumentException {
        if (amount < 0) throw new IllegalArgumentException();
        if (amount > balance) throw new InsufficientFundsException("Lỗi: Số dư không đủ để rút " + amount);
        balance -= amount;
        System.out.println("Rút tiền thành công! Số dư còn lại: " + balance);
    }
}

public class EXCEPTION005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        while (t-- > 0) {
            BankAccount account = new BankAccount(Double.parseDouble(sc.nextLine().trim()));
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) break;
                try {
                    account.withdraw(Double.parseDouble(line));
                } catch (NumberFormatException e) {
                    System.out.println("Lỗi: Vui lòng nhập số hợp lệ!");
                } catch (IllegalArgumentException e) {
                    System.out.println("Lỗi: Số tiền rút không được âm!");
                } catch (InsufficientFundsException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}