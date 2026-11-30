import java.util.Scanner;

public class PowerOfNumber16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("The base is : ");
        int base = sc.nextInt();
        System.out.print("The power is : ");
        int pow = sc.nextInt();
        int sum = 1, i = 1;

        while (i <= pow) {
            sum = sum * base;
            i++;
        }
        System.out.println("The calculate its power : " + sum);
        sc.close();
    }
}
