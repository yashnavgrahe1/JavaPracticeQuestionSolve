import java.util.Scanner;

public class checkANS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the inpute from keybord : ");
        char ch = sc.next().charAt(0);
        if ((ch >= 65 && ch <= 90) || (ch >= 97 && ch <= 122)) {
            System.out.println("its alphabate");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println("num");
        } else {
            System.out.println("sym");
        }
        sc.close();
    }
}
