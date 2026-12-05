import java.util.Scanner;

public class table9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your table number is : ");
        int num = sc.nextInt();
        int i = 1;
        while (i <= num) {
            int j = 1;
            while (j <= 10) {
                System.out.print(i + "*" + j + "=" + (i * j) + "\t");
                j++;
            }
            System.out.println();
            i++;
        }
        sc.close();
    }
}
