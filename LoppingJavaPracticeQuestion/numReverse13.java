import java.util.Scanner;

public class numReverse13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        int sum = 0;
        while (num != 0) {
            int rem = num % 10;
            sum = (sum * 10) + rem;
            num = num / 10;
        }
        System.out.println("the number is reverse order : " + sum);
        sc.close();
    }
}
