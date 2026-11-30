import java.util.Scanner;

public class perEligible {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("input the percentage : ");
        int per = sc.nextInt();
        System.out.print("input the income : ");
        int inc = sc.nextInt();
        if (per <= 78 && inc <= 200000) {
            System.out.println("Eligible");
        } else {
            System.out.println("not eligible");
        }
        sc.close();
    }
}
