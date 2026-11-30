import java.util.Scanner;

public class minValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number A : ");
        int a = sc.nextInt();
        System.out.print("Enter the number B : ");
        int b = sc.nextInt();
        if (b > a) {
            System.out.println("min value is : " + a);
        } else {
            System.out.println("min value is " + b);
        }
        sc.close();
    }
}
