import java.util.Scanner;

public class SumOfAllNaturalNum6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number ");
        int num = sc.nextInt();
        int i = 1, sum = 0;
        while (i <= num) {
            sum = sum + i;
            i++;
        }
        System.out.print("The sum of the number is : " + sum);
        sc.close();
    }
}
