import java.util.Scanner;

public class validTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Angle 1 :");
        int ang1 = sc.nextInt();
        System.out.print("Enter the Angle 2 :");
        int ang2 = sc.nextInt();
        System.out.print("Enter the Angle 3 :");
        int ang3 = sc.nextInt();
        int equlateraltriangle = ang1 + ang2 + ang3;
        if (equlateraltriangle == 180) {
            System.out.println("this is valid triangle");
        } else {
            System.out.println("The is not valid trianlge");
        }
        sc.close();
    }
}
