import java.util.Scanner;

public class peronicNum45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the peronic number (1-N) : ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            int n = i;
            n = (n + 1);
            int res = (i * n);
            if (num >= res) {
                System.out.print(res + " ");
            }
        }
        sc.close();
    }
}
