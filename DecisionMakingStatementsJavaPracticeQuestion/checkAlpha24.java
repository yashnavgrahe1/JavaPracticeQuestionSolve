import java.util.Scanner;

public class checkAlpha24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the character : ");
        char ch = sc.next().charAt(0);
        if ((ch >= 65 && ch <= 90) || (ch >= 97 && ch <= 122)) {
            System.out.println("its Alphabate");
        } else {
            System.out.println("its not Alphabate");
        }
        sc.close();
    }
}
