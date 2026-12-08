import java.util.Scanner;

public class reverseDigitKpos48 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        System.out.print("Enter Which rotate position : ");
        int k = sc.nextInt();
        int k1 = k + 1;
        int ld = num % 10;
        for (int i = 1; i <= 9; i++) {
            if (k == i) {
                while (k1 <= ld) {
                    System.out.print(k1 + " ");
                    k1++;
                }
            }
            if (i == k) {
                int j = 1;
                while (j <= k) {
                    System.out.print(j + " ");
                    j++;
                }
            }
        }
        sc.close();
    }
}
