import java.util.Scanner;

public class sumOfEven7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number 1 to :");
        int num = sc.nextInt();
        int i = 1, sum = 0;
        while (i <= num) {
            if (i % 2 == 0) {
                sum = sum + i;
            }
            i++;
        }
        System.out.println("sum of even number is : " + sum);
        sc.close();
    }
}
