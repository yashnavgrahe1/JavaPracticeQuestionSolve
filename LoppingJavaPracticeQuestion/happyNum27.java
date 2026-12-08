import java.util.Scanner;

public class happyNum27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the happy number : ");
        int num = sc.nextInt();
        int temp = num;
        while (temp != 1 && temp != 4) {
            int sum = 0;
            while (temp != 0) {
                int rem = temp % 10;
                int j = 1, mul = 1;
                while (j <= 2) {
                    mul = mul * rem;
                    j++;
                }
                temp = temp / 10;
                sum = sum + mul;
            }
            temp = sum;
        }
        if (temp == 1) {
            System.out.println("its happy number");
        } else {
            System.out.println("its not happy number ");
        }
        sc.close();
    }
}