import java.util.Scanner;

public class primeFactor38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        while (num != 1) {
            for (int i = 2; i <= 9; i++) {
                if (num % i == 0) {
                    int rem = num / i;
                    num = rem;
                    System.out.print(i + " ");
                    break;
                }
            }
        }
        sc.close();
    }
}
