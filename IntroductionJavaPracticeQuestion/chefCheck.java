import java.util.Scanner;

public class chefCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the 1st cab RS : ");
        int c1 = sc.nextInt();
        System.out.print("Enter the 2st cab RS : ");
        int c2 = sc.nextInt();
        if (c1 < c2) {
            System.out.println("Use first cab");
        } else if (c1 > c2) {
            System.out.println("Use Second cab");
        } else {
            System.out.println("Any");
        }
        sc.close();
    }
}
