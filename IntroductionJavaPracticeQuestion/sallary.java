import java.util.Scanner;

public class sallary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the basic sallary : ");
        double salBasic = sc.nextDouble();
        System.out.print("Enter the House Rent Allowance : ");
        double hra = sc.nextDouble();
        System.out.print("Enter the Dearness Allowance : ");
        double da = sc.nextDouble();
        System.out.print("Enter the TAX : ");
        double tax = sc.nextDouble();
        double res = (salBasic * hra) / 100;
        double res1 = (salBasic * da) / 100;
        double grossal = salBasic + res + res1;
        double res2 = (grossal * tax) / 100;
        double netsal = grossal - res2;
        System.out.println("The Net Sallary is : " + netsal);
        sc.close();
    }
}
