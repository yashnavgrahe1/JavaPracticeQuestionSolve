import java.util.Scanner;

public class calculateNum49 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        int sum = 0, sum1 = 0, pos = 0;
        ;
        int temp = num;
        while (temp != 0) {
            int rem = temp % 10;
            if (pos % 2 == 0) {
                sum = sum + rem;
            } else {
                sum1 = sum1 + rem;
            }
            temp = temp / 10;
            pos++;
        }
        int difference;
        if (sum > sum1) {
            difference = sum - sum1;
        } else {
            difference = sum1 - sum;
        }

        System.out.println("Difference = " + difference);
        sc.close();
    }
}
