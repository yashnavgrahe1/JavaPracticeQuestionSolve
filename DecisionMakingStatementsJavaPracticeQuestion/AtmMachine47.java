import java.util.Scanner;

public class AtmMachine47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your withdral ballance is : ");
        int dollar = sc.nextInt();
        if (dollar % 5 == 0) {
            if (dollar < 120) {
                double res = dollar + 0.50;
                double res2 = 120 - res;
                System.out.println("the remaing ballance is : " + res2);

            } else {
                System.out.println("insuficient balance");
                System.out.println("your account balnce 120 dollar");
            }
        } else {
            System.out.println("Incorrect Withdrawal Amount (not divisble of 5) ");
        }
        sc.close();
    }
}
