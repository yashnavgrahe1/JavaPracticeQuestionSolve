import java.util.Scanner;

public class aramstrongNum33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the aramstrong (1-N) : ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            int temp = i, temp1 = i, temp2 = i, count = 0, sum = 0;
            while (temp != 0) {
                count++;
                temp = temp / 10;
            }
            while (temp1 != 0) {
                int j = 1, mul = 1;
                int rem = temp1 % 10;
                while (j <= count) {
                    mul = mul * rem;
                    j++;
                }
                sum = sum + mul;
                temp1 = temp1 / 10;
            }
            if (sum == temp2) {
                System.out.println(sum);
            }
            sc.close();
        }
    }
}
