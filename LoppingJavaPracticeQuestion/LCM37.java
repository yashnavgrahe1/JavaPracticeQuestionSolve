import java.util.Scanner;

public class LCM37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the num 1 is : ");
        int num1 = sc.nextInt();
        System.out.print("Enter the num 2 is : ");
        int num2 = sc.nextInt();
        int max = 0;
        for (int i = 1; i <= 9; i++) {
            if (num1 % i == 0 && num2 % 2 == 0) {
                max = i;
            }
        }
        int res = max * max;
        System.out.println("LCM : " + res);
        sc.close();
    }
}
