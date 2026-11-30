import java.util.Scanner;

public class neon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        int temp = num;
        int sq = num * num;
        int sum = 0;
        while (sq != 0) {
            int rem = sq % 10;
            sum = sum + rem;
            sq = sq / 10;
        }
        if (sum == temp) {
            System.out.println("its neon number");
        } else {
            System.out.println("its not neon number");
        }
        sc.close();
    }
}
