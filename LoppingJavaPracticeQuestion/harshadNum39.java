import java.util.Scanner;

public class harshadNum39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Harshad Number is : ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            int sum = 0, temp = i;

            while (temp != 0) {
                int rem = temp % 10;
                sum = sum + rem;
                temp = temp / 10;
            }

            if (i % sum == 0) {
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
}
