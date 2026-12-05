import java.util.Scanner;

public class HCF36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number 1 is : ");
        int num1 = sc.nextInt();
        System.out.print("Enter the number 2 is : ");
        int num2 = sc.nextInt();
        int max = 0;
        for (int i = 1; i <= 9; i++) {
            if (num1 % i == 0 && num2 % i == 0) {
                max = i;
            }
        }
        System.out.println("the largest value is : " + max);
        sc.close();
    }
}
