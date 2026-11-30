import java.util.Scanner;

public class spyNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter spy number is : ");
        int num = sc.nextInt();
        int temp = num;
        int sum = 0, mul = 1;
        while (temp != 0) {
            int rem = temp % 10;
            sum = sum + rem;
            mul = mul * rem;
            temp = temp / 10;
        }
        if (sum == mul) {
            System.out.println("its spy number");
        } else {
            System.out.println("its not spy number");
        }
        sc.close();
    }
}
