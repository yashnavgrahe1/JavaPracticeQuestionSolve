import java.util.Scanner;

public class kaprekarNum42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the kaprekar number is : ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            int temp = i, count = 0, j = 0, sum = 0, sum1 = 0;
            int sq = i * i;
            while (temp != 0) {
                count++;
                temp = temp / 10;
            }
            while (j < count) {
                int rem = sq % 10;
                sum = (sum * 10) + rem;
                sq = sq / 10;
                j++;
            }
            int temp1 = sum;
            while (temp1 != 0) {
                int rem1 = temp1 % 10;
                sum1 = (sum1 * 10) + rem1;
                temp1 = temp1 / 10;
            }
            int res = sum1 + sq;
            if (res == i) {
                System.out.println(res);
            }
        }
        sc.close();
    }
}
