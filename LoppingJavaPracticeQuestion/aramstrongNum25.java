import java.util.Scanner;

public class aramstrongNum25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the aramstrong number is : ");
        int num = sc.nextInt();
        int count = 0, sum = 0, temp = num, temp1 = num;
        while (num != 0) {
            count++;
            num /= 10;
        }
        while (temp != 0) {
            int i = 1, mul = 1;
            int rem = temp % 10;
            while (i <= count) {
                mul = mul * rem;
                i++;
            }
            sum = sum + mul;
            temp = temp / 10;
        }
        if (temp1 == sum) {
            System.out.println("Aramstrong number");
        } else {
            System.out.println("Not Aramstrong");
        }
        sc.close();
    }
}
