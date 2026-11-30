import java.util.Scanner;

public class maxTwo17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the num1 value : ");
        int num1 = sc.nextInt();
        System.out.print("Enter the num2 value : ");
        int num2 = sc.nextInt();
        if (num1 > num2) {
            System.out.println("the max value is : " + num1);
        } else {
            System.out.println("the max value is : " + num2);
        }
        sc.close();
    }
}
