import java.util.Scanner;

public class checkTheCTS36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age : ");
        int age = sc.nextInt();
        if (age <= 13) {
            System.out.println("children");
        } else if (age >= 13 && age <= 19) {
            System.out.println("teenager");
        } else if (age >= 19 && age <= 59) {
            System.out.println("Adult");
        } else {
            System.out.println("sinior citizen");
        }
        sc.close();
    }
}
