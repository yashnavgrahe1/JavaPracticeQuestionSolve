import java.util.Scanner;

public class spyNum28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the spy number is ");
        int num = sc.nextInt();
        int sum = 0, mul = 1;
        while (num != 0) {
            int rem = num % 10;
            sum = sum + rem;
            mul = mul * rem;
            num = num / 10;
        }
        if (mul == sum) {
            System.out.println("this is spy number");
        } else {
            System.out.println("its not spy number");
        }
        sc.close();
    }
}
