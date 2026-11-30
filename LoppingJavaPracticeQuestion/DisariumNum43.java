import java.util.Scanner;

public class DisariumNum43 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Disarium Num : ");
        int num = sc.nextInt();
        int temp = num, sum = 0, sum1 = 0;
        while (temp != 0) {
            int rem = temp % 10;
            sum = (sum * 10) + rem;
            temp = temp / 10;
        }
        int temp1 = sum;
        int count = 0;
        while (temp1 != 0) {
            int mul = 1, i = 0;
            count++;
            int rem1 = temp1 % 10;
            while (i < count) {
                mul = mul * rem1;
                i++;
            }
            temp1 = temp1 / 10;
            sum1 = sum1 + mul;
        }
        if (sum1 == num) {
            System.out.println("Disarium Number ");
        } else {
            System.out.println("not Disarium ");
        }
        sc.close();
    }
}
