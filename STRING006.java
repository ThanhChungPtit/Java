import java.util.Scanner;

public class STRING006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = Integer.parseInt(sc.nextLine());
        while (n-- > 0) {
            String s = sc.nextLine();
            StringBuilder res = new StringBuilder();
            for (char c : s.toCharArray()) {
                if (c >= 'A' && c <= 'Z') {
                    res.append(c);
                }
            }
            System.out.println("My initials are: " + res.toString());
        }
    }
}