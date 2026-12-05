import java.util.Scanner;

public class triangleValidOrNot2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the triangle a side : ");
        int a = sc.nextInt();
        System.out.print("Enter the triangle b side : ");
        int b = sc.nextInt();
        System.out.print("Enter the triangle c side : ");
        int c = sc.nextInt();
        if ((a + b > c) && (a + c > b) && (b + c > a)) {
            System.out.println("valid triangle");
        } else {
            System.out.println("invalid triangle");
        }
        sc.close();
    }
}
