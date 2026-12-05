import java.util.Scanner;

public class oddNum5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number 1 to : ");
        int odd = sc.nextInt();
        int i = 1;
        while (i <= odd) {
            if (i % 2 == 1) {
                System.out.println(i);
            }
            i++;
        }
        sc.close();
    }
}
