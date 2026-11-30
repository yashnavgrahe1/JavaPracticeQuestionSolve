import java.util.Scanner;

public class maxOrMin41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int min = 0, max = 0;
        while (num != 0) {
            int rem = num % 10;
            int value = rem;
            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }

            num = num / 10;
        }
        System.out.println("the minimum value : " + min);
        System.out.println("the maximum value : " + max);
        sc.close();
    }
}
