import java.util.Scanner;

public class maxValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number A is ");
        int a = sc.nextInt();
        System.out.print("Enter the number B is ");
        int b = sc.nextInt();
        System.out.print("Enter the number c is ");
        int c = sc.nextInt();
        if (a > b || a > c) {
            System.out.println("Maximum : " + a);
        } else if (b > a || b > c) {
            System.out.println("Maximum : " + b);
        } else {
            System.out.println("maximum : " + c);
        }
        sc.close();
    }
}
