import java.util.Scanner;

public class banking59 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" 1: Deposit \n 2: Withdraw \n 3: Check Balance \n 4: Exit");
        System.out.print("Enter your choice : ");
        int choice = sc.nextInt();
        double bal = 5000;
        double newbal, depo = 0;
        switch (choice) {
            case 1:
                System.out.print("Enter the deposite amount : ");
                depo = sc.nextDouble();
                System.out.println("Enter the diposite Amount : " + depo);
                newbal = bal + depo;
                System.out.print("After deposite amount your new bllance is : " + newbal);
                break;
            case 2:
                System.out.println("withdraw Amount : ");
                break;
            case 3:
                newbal = bal + depo;
                System.out.println("Check balance : " + newbal);
                break;
            case 4:
                System.out.println("exit user");
                break;
            default:
                System.out.println("Invalid user");
                break;
        }
        sc.close();
    }
}
