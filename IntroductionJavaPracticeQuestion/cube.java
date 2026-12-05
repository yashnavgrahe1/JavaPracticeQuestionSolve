import java.util.Scanner;

public class cube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the cube value :");
        int cube = sc.nextInt();
        int i = 1, sum = 1;
        while (i <= 3) {
            sum = sum * cube;
            i++;

        }
        System.out.println("The cube is : " + sum);
        sc.close();
    }
}
