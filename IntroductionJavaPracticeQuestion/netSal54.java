import java.util.Scanner;

public class netSal54 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("the basic sallary is : ");
        int bs = sc.nextInt();
        System.out.print("The tax is % : ");
        int tax = sc.nextInt();
        int ta = (bs / 100) * tax;
        int netsal = bs - ta;
        System.out.println("Net Sallary : " + netsal);
        sc.close();
    }

}
