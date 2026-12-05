import java.util.Scanner;

public class strongNum24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        int sum = 0, temp1 = num;
        while (num != 0) {
            int rem = num % 10;
            int temp = 1, i = 1;
            while (i <= rem) {
                temp = temp * i;
                i++;
            }
            sum = sum + temp;
            num = num / 10;
        }
        if (sum == temp1) {
            System.out.println("strong num");
        } else {
            System.out.println("its'n storng number ");
        }
        sc.close();
    }
}
