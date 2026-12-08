import java.util.Scanner;

public class twinPrimeNum46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the prime number (1-N) : ");
        int num = sc.nextInt();
        int prevPrime = 0;
        for (int i = 1; i <= num; i++) {
            int temp = i, j = 1, count = 0;
            while (j <= i) {
                if (temp % j == 0 && temp % temp == 0) {
                    count++;
                }
                j++;
            }
            if (count == 2) {
                if (prevPrime != 0 && (i - prevPrime == 2)) {
                    System.out.print("(" + prevPrime + "," + i + ") ");
                }
                prevPrime = i;
            }
        }
        sc.close();
    }
}
