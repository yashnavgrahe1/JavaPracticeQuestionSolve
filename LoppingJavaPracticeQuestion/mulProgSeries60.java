import java.util.Scanner;

public class mulProgSeries60 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number for its serice (1-N) : ");
        int num = sc.nextInt();
        int temp = 3;
        System.out.print(temp + " ");
        for (int i = 1; i <= (num - 1); i++) {
            int res = temp * 2;
            System.out.print(res + " ");
            temp = res;
        }
        sc.close();
    }
}
