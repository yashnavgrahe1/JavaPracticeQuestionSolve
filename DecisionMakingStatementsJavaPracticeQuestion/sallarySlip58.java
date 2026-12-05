import java.util.Scanner;

public class sallarySlip58 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("employee level (1-3) : ");
        int sal = sc.nextInt();
        switch (sal) {
            case 1:
                System.out.println("Junior (20,000 - 30,000)");
                break;
            case 2:
                System.out.println("Mid (31,000 - 50,000)");
                break;
            case 3:
                System.out.println("Senior (51,000 - 80,000)");
                break;
            default:
                System.out.println("Invalid User");
                break;
        }
        sc.close();
    }
}
