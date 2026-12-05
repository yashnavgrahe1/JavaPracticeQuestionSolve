import java.util.Scanner;

public class StrongNum32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the strong number (1-N) : ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            int temp = i, temp2 = i, sum = 0;
            while (temp != 0) {
                int j = 1, mul = 1;
                int rem = temp % 10;
                while (j <= rem) {
                    mul = mul * j;
                    j++;
                }
                temp = temp / 10;
                sum = sum + mul;
            }
            if (sum == temp2) {
                System.out.println(temp2);
            }
        }
        sc.close();
    }
}
