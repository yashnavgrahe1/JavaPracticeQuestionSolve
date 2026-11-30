import java.util.Scanner;

public class spy23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the spy num : ");
        int spy = sc.nextInt();
        int sum = 0, pro = 1;

        while (spy != 0) {
            int rem = spy % 10;
            sum = sum + rem;
            pro = pro * rem;
            spy = spy / 10;
        }
        if (sum == pro) {
            System.out.println("spy number ");
        } else {
            System.out.println("not spy number");
        }
        sc.close();
    }
}
