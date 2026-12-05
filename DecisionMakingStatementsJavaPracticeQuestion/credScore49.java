import java.util.Scanner;

public class credScore49 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your score : ");
        int score = sc.nextInt();
        if (score >= 750) {
            System.out.println("Yes  :: it is possible to access CRED programs");
        } else {
            System.out.println("No ::  it is access to CRED programs.");
        }
        sc.close();
    }
}
