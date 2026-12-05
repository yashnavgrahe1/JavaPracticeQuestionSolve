import java.util.Scanner;

public class palindromNum22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the palindrom number is : ");
        int palin = sc.nextInt();
        int temp = palin;
        int sum = 0;
        while (palin != 0) {
            int rem = palin % 10;
            sum = (sum * 10) + rem;
            palin = palin / 10;
        }
        System.out.println(sum);
        if (temp == sum) {
            System.out.println("palindrom num");
        } else {
            System.out.println("not palindrom num");
        }
        sc.close();
    }
}
