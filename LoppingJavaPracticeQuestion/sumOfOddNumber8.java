import java.util.Scanner;

public class sumOfOddNumber8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        int i = 1, sum = 0;
        while (i <= num) {
            if (i % 2 == 1) {
                sum += i;
            }
            i++;
        }
        System.out.println("the sum of odd number is : " + sum);
        sc.close();
    }
}
