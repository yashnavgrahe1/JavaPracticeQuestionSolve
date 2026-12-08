import java.util.Scanner;

public class automorphicNum40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            int temp = i, sum = 0, sum1 = 0;
            int sqr = i * i;
            int sq = sqr;
            while (temp != 0) {
                int rem = temp % 10;
                int rem1 = sq % 10;
                sum = (sum * 10) + rem;
                sum1 = (sum1 * 10) + rem1;
                temp = temp / 10;
            }
            if (sum == sum1) {
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
}
