import java.util.Scanner;

public class seasion38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the seasion : ");
        int s = sc.nextInt();
        if (12 == s || 1 == s || 2 == s) {
            System.out.println("winter");
        } else if (3 == s || 4 == s || 5 == s) {
            System.out.println("spring");
        } else if (6 == s || 7 == s || 8 == s) {
            System.out.println("summer");
        } else if (9 == s || 10 == s || 11 == s) {
            System.out.println("autumn");
        } else {
            System.out.println("Invalid User");
        }
        sc.close();
    }
}
