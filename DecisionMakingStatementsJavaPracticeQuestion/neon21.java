import java.util.Scanner;

public class neon21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the neon number : ");
        int neon = sc.nextInt();
        int temp = neon * neon;
        int sum = 0;
        while (temp != 0) {
            int rem = temp % 10;
            sum = sum + rem;
            temp = temp / 10;

        }
        if (neon == sum) {
            System.out.println("neon number");
        } else {
            System.out.println("not neon number");
        }
        sc.close();
    }
}
