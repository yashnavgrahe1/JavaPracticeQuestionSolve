import java.util.Scanner;

public class duckNum23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        boolean flag = false;
        while (num != 0) {
            int rem = num % 10;
            if (rem == 0) {
                flag = true;
            }
            num = num / 10;
        }
        if (flag) {
            System.out.println("duck num");
        } else {
            System.out.println("its not duck");
        }
        sc.close();
    }
}
