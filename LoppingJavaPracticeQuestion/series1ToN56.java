import java.util.Scanner;

public class series1ToN56 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is (1-N) : ");
        int num = sc.nextInt();
        int temp = 7, temp1 = 3;
        System.out.print(temp + " ");
        for (int i = 1; i <= (num - 1); i++) {
            int res = temp1 + temp;
            System.out.print(res + " ");
            temp = res;
            temp1 = temp1 + 2;
        }
        sc.close();
    }
}
