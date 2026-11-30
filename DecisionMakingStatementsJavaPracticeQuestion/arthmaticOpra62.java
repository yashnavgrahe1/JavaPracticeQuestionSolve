import java.util.Scanner;

public class arthmaticOpra62 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" 1 : Addition \n 2 : Subtraction \n 3 : Multiplication \n 4 : Division");
        System.out.print("Choice your number is : ");
        int choice = sc.nextInt();
        int num1, num2;
        switch (choice) {
            case 1:
                System.out.print("Enter the number 1st : ");
                num1 = sc.nextInt();
                System.out.print("Enter the number 2nd : ");
                num2 = sc.nextInt();
                System.out.println("The Addition of a number is : " + (num1 + num2));
                break;
            case 2:
                System.out.print("Enter the number 1st : ");
                num1 = sc.nextInt();
                System.out.print("Enter the number 2nd : ");
                num2 = sc.nextInt();
                System.out.println("The substraction of a number is : " + (num1 - num2));
                break;
            case 3:
                System.out.print("Enter the number 1st : ");
                num1 = sc.nextInt();
                System.out.print("Enter the number 2nd : ");
                num2 = sc.nextInt();
                System.out.println("The multiplication of a number is : " + (num1 * num2));
                break;
            case 4:
                System.out.print("Enter the number 1st : ");
                num1 = sc.nextInt();
                System.out.print("Enter the number 2nd : ");
                num2 = sc.nextInt();
                System.out.println("The division of a number is : " + (num1 / num2));
                break;
            default:
                System.out.print(":: Invalid User ::");
                break;
        }
        sc.close();
    }
}
