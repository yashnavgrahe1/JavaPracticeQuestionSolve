import java.util.Scanner;

public class AtmMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the withdrawal amount : ");
        int x = sc.nextInt();
        System.out.print("Enter the initial balance : ");
        double y = sc.nextDouble();
        if (x % 5 == 0 && y >= (x + 0.50)) {
            y = y - x - 0.50;
        }
        System.out.print("the current bank balance : " + y);
        sc.close();
    }
}
