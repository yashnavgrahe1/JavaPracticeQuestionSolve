import java.util.Scanner;

public class minValue3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Value of A ");
        int a = sc.nextInt();
        System.out.print("Enter the Value of B ");
        int b = sc.nextInt();
        System.out.print("Enter the Value of C ");
        int c = sc.nextInt();
        if (a < b && a < c) {
            System.out.println("The min Value is : " + a);
        } else if (b < a && b < c) {
            System.out.println("The min Value is : " + b);
        } else {
            System.out.println("The min Value is : " + c);
        }
        sc.close();
    }
}
