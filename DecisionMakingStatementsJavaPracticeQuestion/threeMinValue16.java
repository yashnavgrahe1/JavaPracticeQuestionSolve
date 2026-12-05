import java.util.Scanner;

public class threeMinValue16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the num1 : ");
        int num1 = sc.nextInt();
        System.out.print("Enter the num2 : ");
        int num2 = sc.nextInt();
        System.out.print("Enter the num3 : ");
        int num3 = sc.nextInt();
        if (num1 < num2 && num1 < num3) {
            System.out.println("the min value is : " + num1);
        } else if (num2 < num1 && num2 < num3) {
            System.out.println("the min value is : " + num2);
        } else {
            System.out.println("the min value is : " + num3);
        }
        sc.close();
    }
}
