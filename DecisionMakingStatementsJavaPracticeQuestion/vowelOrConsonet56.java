import java.util.Scanner;

public class vowelOrConsonet56 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String args[]) {
        System.out.print("Enter the a to z for find vowel or consonent : ");
        char ch = sc.next().charAt(0);
        int type = 0;
        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
                    || ch == 'O' || ch == 'U') {
                type = 1;
            } else {
                type = 2;
            }
        }
        switch (type) {
            case 1:
                System.out.println("This are vowel");
                break;
            case 2:
                System.out.println("This consonent");
                break;
            default:
                System.out.println("invalid user");
        }
        sc.close();
    }
}
