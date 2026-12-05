import java.util.Scanner;

public class vote {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age : ");
        int age = sc.nextInt();
        if (age >= 18) {
            System.out.print("You can Vote");
        } else {
            System.out.println("You Can't vote");
        }
        sc.close();
    }
}
