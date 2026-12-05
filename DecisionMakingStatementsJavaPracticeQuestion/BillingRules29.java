import java.util.Scanner;

public class BillingRules29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the riding : ");
        int reding = sc.nextInt();
        double res, res1;
        if (reding <= 50) {
            res = reding * 0.50;
        } else if (reding <= 100) {
            res = reding * 0.75;
        } else if (reding <= 150) {
            res = reding * 1.20;
        } else {
            res = reding * 1.50;
        }
        res1 = res + (res * 20.0 / 100.0);

        System.out.println("After calculating the bill, add a surcharge of 20 percent : " + res1);
        sc.close();
    }
}
