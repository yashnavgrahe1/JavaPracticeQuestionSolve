import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Leap Year :");
        int lp = sc.nextInt();
        if ((lp % 4 == 0 && lp % 100 != 0) || lp % 400 == 0) {
            System.out.println("Leap Year");
        } else {
            System.out.println("not Leap Year");
        }
        sc.close();
    }
}
