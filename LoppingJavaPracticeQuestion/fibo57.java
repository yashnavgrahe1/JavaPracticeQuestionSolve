import java.util.Scanner;

public class fibo57 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the fibo number is (1-N) :");
        int num = sc.nextInt();
        int temp1 = 1;
        int temp2 = 1;
        System.out.print(temp1 + " " + temp2 + " ");
        for (int i = 1; i <= (num - 2); i++) {
            int res = temp1 + temp2;
            temp1 = temp2;
            temp2 = res;
            System.out.print(res + " ");
        }
        sc.close();
    }
}
