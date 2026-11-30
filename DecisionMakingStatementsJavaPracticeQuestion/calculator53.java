import java.util.Scanner;

public class calculator53 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number 1st : ");
        int num1 = sc.nextInt();
        System.out.print("Enter the number 2nd : ");
        int num2 = sc.nextInt();
        System.out.println("Enter the arthmatic operation sym : ");
        System.out.println(" 1 : addition \n 2 : Multiplication \n 3 : Divsion \n 4 : substraction");
        int abs = sc.nextInt();
        int res;

        switch (abs) {
            case 1:
                res = num1 + num2;
                System.out.println("The adition of number is : " + res);
                break;
            case 2:
                res = num1 * num2;
                System.out.println("The Multiplication of number is : " + res);
                break;
            case 3:
                res = num1 / num2;
                System.out.println("The Division of number is : " + res);
                break;
            case 4:
                res = num1 - num2;
                System.out.println("The substraction of number is : " + res);
                break;
            default:
                System.out.println("Invalid user");
                break;
        }
        sc.close();
    }
}
