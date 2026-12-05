import java.util.Scanner;

public class GreterThan10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number A : ");
        int a = sc.nextInt();
        System.out.print("Enter the number B : ");
        int b = sc.nextInt();
        int res = a - b;
        if (res >= 10) {
            System.out.println("Diffrance greater then 10");
        } else {
            System.out.println("Diffrance not greater then 10");
        }
        sc.close();
    }
}
