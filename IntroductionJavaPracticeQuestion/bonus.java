import java.util.Scanner;

public class bonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rating : ");
        int r = sc.nextInt();
        if (8 <= r) {
            System.out.println("bonus 15%");
        } else if (8 >= r) {
            System.out.println("bonus 10%");
        } else {
            System.out.println("no bonus");
        }
        sc.close();
    }
}
