import java.util.Scanner;

public class AtmMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read withdrawal amount (integer) and initial balance (double)
        int x = sc.nextInt();
        double y = sc.nextDouble();

        // Check:
        // 1. x must be a multiple of 5
        // 2. balance y must cover x + 0.50 charge
        if (x % 5 == 0 && y >= (x + 0.50)) {
            y = y - x - 0.50;
        }

        // Print final balance formatted to 2 decimal places
        System.out.printf("%.2f\n", y);
    }
}
