import java.util.Scanner;

public class perfectNum22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the perfect number is : ");
        int num = sc.nextInt();
        int temp = num;
        int i = 1, sum = 0;
        while (i < num) {
            if (num % i == 0) {
                sum = sum + i;
            }
            i++;
        }
        if (sum == temp) {
            System.out.println("the perfect number");
        } else {
            System.out.println("its not perfect number");
        }
        sc.close();
    }
}
