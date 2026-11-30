import java.util.Scanner;

public class perfectNum1ToN30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the perfect number (1-N) : ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            int sum = 0, j = 1;
            while (j < i) {
                if (i % j == 0) {
                    sum = sum + j;
                }
                j++;
            }
            if (i == sum) {
                System.out.println(i);
            }
        }
        sc.close();
    }
}
