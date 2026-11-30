import java.util.Scanner;

public class menuDriven63 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(
                " 1 : Check whether a number is positive, negative, or zero \n 2 : Check whether a number is even or odd \n 3 : Find the maximum number between two numbers");
        char ch;
        do {
            System.out.print("Enter the number chouse (1-3) : ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter the number : ");
                    int num = sc.nextInt();
                    if (0 < num) {
                        System.out.println("number is positive");
                    } else if (0 > num) {
                        System.out.println("number is negative");
                    } else {
                        System.out.println("number is zero");
                    }
                    break;
                case 2:
                    System.out.print("Enter the number check Even or Odd : ");
                    int evanOrOdd = sc.nextInt();
                    if (evanOrOdd % 2 == 0) {
                        System.out.println("Number is Even");
                    } else {
                        System.out.println("Number is Odd");
                    }
                    break;
                case 3:
                    System.out.println();
                    System.out.print("Enter the number A : ");
                    int a = sc.nextInt();
                    System.out.print("Enter the number B : ");
                    int b = sc.nextInt();
                    if (a > b) {
                        System.out.println("A is greater");
                    } else {
                        System.out.println("b is greater");
                    }
                    break;
                default:
                    System.out.println("Invalid user");
                    break;
            }
            System.out.print("do you want to continue so press 'y' or 'n' : ");
            ch = sc.next().charAt(0);
        } while ((ch == 'y' || ch != 'n'));
        sc.close();
    }
}
