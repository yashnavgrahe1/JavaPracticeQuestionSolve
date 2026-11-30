import java.util.Scanner;

public class checkForScolership39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Attendance : ");
        int a = sc.nextInt();
        System.out.print("Enter the Marks : ");
        int m = sc.nextInt();
        if (a >= 75 && m >= 80) {
            System.out.println("Eligible for scolership");
        } else {
            System.out.println("You not eligible for scolership");
        }
        sc.close();
    }
}
