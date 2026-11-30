import java.util.Scanner;

public class evenOrOdd1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number is : ");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println("Its even number");
        } else {
            System.out.println("Its Odd number");
        }
        sc.close();
    }
}
