import java.util.Scanner;

public class toggleCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Character is : ");
        char ch = sc.next().charAt(0);
        if (ch >= 65 && ch <= 90) {
            ch = (char) (ch + 32);
            System.out.println("The toggle latter is : " + ch);
        } else if (ch >= 97 && ch <= 122) {
            ch = (char) (ch - 32);
            System.out.println("The toggle latter is : " + ch);
        } else {
            System.out.println("not found in this");
        }
        sc.close();
    }
}
