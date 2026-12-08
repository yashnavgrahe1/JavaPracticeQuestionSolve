import java.util.Scanner;

public class series54 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number (1-N) : ");
        int num = sc.nextInt();
        int temp = 1;
        System.out.print(temp + " ");
        for (int i = 1; i <= (num - 1); i++) {
            int res = i + temp;
            System.out.print(res + " ");
            temp = res;
        }
        sc.close();
    }
}
