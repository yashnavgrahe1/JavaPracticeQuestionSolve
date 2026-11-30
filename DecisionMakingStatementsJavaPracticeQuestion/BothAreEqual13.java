import java.util.Scanner;

public class BothAreEqual13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number 1 is : ");
        int num1 = sc.nextInt();
        System.out.print("Enter the number 2 is : ");
        int num2 = sc.nextInt();
        if (num1 == num2) {
            System.out.println("both are equal");
        } else {
            System.out.println("not equal");
        }
        sc.close();
    }
}
