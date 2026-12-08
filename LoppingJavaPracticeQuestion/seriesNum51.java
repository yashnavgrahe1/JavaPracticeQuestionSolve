import java.util.Scanner;

public class seriesNum51 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number pair : ");
        int num = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= num; i++) {
            sum = sum + 2;
            System.out.print(i + " " + sum + " ");
        }
        sc.close();
    }
}
