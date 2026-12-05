import java.util.Scanner;

public class checkMax11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number a is : ");
        int a = sc.nextInt();
        System.out.print("Enter number b is : ");
        int b = sc.nextInt();
        System.out.print("Enter number c is : ");
        int c = sc.nextInt();
        if (a > b) {
            System.out.println("max num is : " + a);
        }
        if (b > a) {
            System.out.println("max num is : " + b);
        } else {
            System.out.println("max num is : " + c);
        }
        sc.close();
    }
}
