import java.util.Scanner;

public class sericesMul55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is (1-N) : ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            int res = i * 5;
            int res1 = i * 3;
            System.out.print(res + " " + res1 + " ");
        }
        sc.close();
    }
}
