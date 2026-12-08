import java.util.Scanner;

public class patternMultiplied58 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            int res = i * (i + 1);
            System.out.print(res + " ");
        }
        sc.close();
    }
}
