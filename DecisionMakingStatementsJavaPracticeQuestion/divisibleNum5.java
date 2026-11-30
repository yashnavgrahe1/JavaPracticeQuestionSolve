import java.util.Scanner;

public class divisibleNum5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is ");
        int num = sc.nextInt();
        if (num % 5 == 0 && num % 11 == 0) {
            System.out.println("Its is divisible");
        } else {
            System.out.println("Its not divisible");
        }
        sc.close();
    }
}
