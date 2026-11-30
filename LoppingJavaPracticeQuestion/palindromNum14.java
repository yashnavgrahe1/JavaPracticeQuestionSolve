import java.util.Scanner;

public class palindromNum14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the palindrom number is : ");
        int num = sc.nextInt();
        int sum = 0;
        int temp = num;
        while (num != 0) {
            int rem = num % 10;
            sum = (sum * 10) + rem;
            num = num / 10;
        }
        if (temp == sum) {
            System.out.println("palindrom number");
        } else {
            System.out.println("its not palindrom number");
        }
        sc.close();
    }
}
