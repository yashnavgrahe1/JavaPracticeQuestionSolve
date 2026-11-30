import java.util.Scanner;

public class happyNum27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the happy number : ");
        int num = sc.nextInt();
        int sum = 0;// 825
        while (num != 0) {
            int rem = num % 10;
            sum = sum + (rem * rem);
            num = num / 10;

        }
    }
}
