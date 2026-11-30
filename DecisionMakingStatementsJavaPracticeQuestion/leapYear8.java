import java.util.Scanner;

public class leapYear8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        if (((num % 4 == 0) && (num % 100 != 0)) || num % 400 == 0) {
            System.out.println("Its a leap year");
        } else {
            System.out.println("not leap year");
        }
        sc.close();
    }
}
