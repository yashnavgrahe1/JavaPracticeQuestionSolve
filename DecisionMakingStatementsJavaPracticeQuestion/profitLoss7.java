import java.util.Scanner;

public class profitLoss7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the selling price : ");
        int sp = sc.nextInt();
        System.out.println("Enter the cost price : ");
        int cp = sc.nextInt();
        if (cp > sp) {
            System.out.println("profit");
        } else {
            System.out.println("loss");
        }
        sc.close();
    }
}
