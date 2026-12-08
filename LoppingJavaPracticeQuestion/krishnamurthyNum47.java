import java.util.Scanner;

public class krishnamurthyNum47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Krishnamurthy Number check : ");
        int num = sc.nextInt();
        int temp = num;
        int sum = 0;
        while (temp != 0) {
            int rem = temp % 10;
            int mul = 1, j = 1;
            while (j <= rem) {
                mul = mul * j;
                j++;
            }
            sum = sum + mul;
            temp = temp / 10;
        }
        if (num == sum) {
            System.out.println("Krishnamurthy Number number : " + sum);
        } else {
            System.out.println("its not Krishnamurthy Number");
        }
        sc.close();
    }
}
