import java.util.Scanner;

public class valueEqual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value A : ");
        int a = sc.nextInt();
        System.out.print("Enter the value B : ");
        int b = sc.nextInt();
        if (a == b) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }
        sc.close();
    }
}
