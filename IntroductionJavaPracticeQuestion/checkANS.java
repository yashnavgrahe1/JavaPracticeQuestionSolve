import java.util.Scanner;

public class checkANS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the inpute from keybord : ");
        char ch = sc.next().charAt(0);
        char a = 'a';
        char A = 'A';
        char d = '0';
        boolean res = false;
        boolean res1 = false;
        while (a <= 'z' && A <= 'Y') {
            if (ch == a || ch == A) {
                res = true;
                break;
            }
            a++;
            A++;
        }
        while (d <= '9') {
            if (ch == d) {
                res1 = true;
                break;
            }
            d++;
        }
        if (res) {
            System.out.println("Alphabate");
        } else if (res1) {
            System.out.println("Numric");
        } else {
            System.out.println("special");
        }
        sc.close();
    }
}
