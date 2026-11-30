import java.util.Scanner;

public class twinPrimeNum46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the prime number (1-N) : ");
        int num = sc.nextInt();

        for (int i = 3; i <= num; i++) {
            int count = 0, k = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 2) {
                while (k < 2) {
                    int k1 = 0, k2 = 0;
                    if (k == 0) {
                        k1 = i;
                    } else if (k == 1) {
                        k2 = i;
                    }
                    System.out.print("(" + k1 + "," + k2 + ")");
                    k++;
                }
            }
        }
    }
}
