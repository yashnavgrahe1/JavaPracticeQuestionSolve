import java.util.Scanner;

public class profitLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Cost Price : ");
        int cp = sc.nextInt();
        System.out.print("Enter Selling Price : ");
        int sp = sc.nextInt();
        if (sp > cp) {
            System.out.println("profit");
        } else if (sp < cp) {
            System.out.println("Loss");
        } else {
            System.out.println("No profit And No loss");
        }
        sc.close();
    }
}
