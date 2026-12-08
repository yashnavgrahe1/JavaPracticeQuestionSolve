import java.util.Scanner;

public class cubeNum52 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is ");
        int num = sc.nextInt();
        int sum = 0;
        while (num >= 1) {
            int mul = 1, j = 1;
            sum = sum + 2;
            while (j <= 3) {
                mul = mul * num;
                j++;
            }
            System.out.print(sum + " " + mul + " ");
            num--;
        }
        sc.close();
    }
}
