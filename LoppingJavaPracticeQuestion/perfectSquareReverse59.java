import java.util.Scanner;

public class perfectSquareReverse59 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the perfect square reverse : ");
        int num = sc.nextInt();
        for (int i = num; i >= 1; i--) {
            int j = 1, mul = 1;
            while (j <= 2) {
                mul = mul * i;
                j++;
            }
            System.out.print(mul + " ");
        }
        sc.close();
    }
}
