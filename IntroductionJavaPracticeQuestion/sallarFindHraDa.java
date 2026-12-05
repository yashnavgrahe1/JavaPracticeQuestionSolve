import java.util.Scanner;

public class sallarFindHraDa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the basic sallary : ");
        int bs = sc.nextInt();
        System.out.print("Enter the gross sallary : ");
        int gs = sc.nextInt();
        int res = gs - bs;
        System.out.println("gross sal - basic sal : " + res);
        int hra = res / 2;
        int da = res / 2;
        System.out.println("The HRA : " + hra);
        System.out.println("The DA : " + da);
        sc.close();
    }
}
