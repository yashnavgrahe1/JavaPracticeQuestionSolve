import java.util.Scanner;

public class neonNum26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the neon number is : ");
        int num = sc.nextInt();
        int sum = 0, temp1 = num;
        int temp = num * num;
        while (temp != 0) {
            int rem = temp % 10;
            sum = sum + rem;
            temp = temp / 10;
        }
        if (sum == temp1) {
            System.out.println("neon number");
        } else {
            System.out.println("not neon number");
        }
        sc.close();
    }
}
