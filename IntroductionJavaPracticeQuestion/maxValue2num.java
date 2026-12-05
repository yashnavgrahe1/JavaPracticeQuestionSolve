import java.util.Scanner;

public class maxValue2num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number A : ");
        int a = sc.nextInt();
        System.out.print("Enter the number B : ");
        int b = sc.nextInt();
        if (a > b) {
            System.out.println("The max value is : " + a);
        } else {
            {
                System.out.println("The max value is : " + b);
            }
        }
        sc.close();
    }
}
