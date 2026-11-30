import java.util.Scanner;

public class someAngles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Angle 1 : ");
        int a = sc.nextInt();
        System.out.print("Enter Angle 2 : ");
        int b = sc.nextInt();
        System.out.print("Enter Angle 3 : ");
        int c = sc.nextInt();
        if ((a + b > c) && (a + c > b) && (b + c > a)) {
            if (a == b && b == c) {
                System.out.println("Equilateral Triangle");
            } else if (a == b || b == c || a == c) {
                System.out.println("Isosceles Triangle");
            } else {
                System.out.println("Scalene Triangle");
            }
        } else {
            System.out.println("These side lengths do not form a valid triangle.");
        }
        sc.close();
    }
}
