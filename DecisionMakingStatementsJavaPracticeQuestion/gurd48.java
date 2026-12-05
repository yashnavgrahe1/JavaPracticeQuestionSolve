import java.util.Scanner;

public class gurd48 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ezio manipulate : ");
        int ezio = sc.nextInt();
        System.out.print("number of Gurds : ");
        int gurd = sc.nextInt();
        if (ezio > gurd) {
            System.out.println("yes");
        } else if (ezio < gurd) {
            System.out.println("No");
        } else if (ezio == gurd) {
            System.out.println("yes");
        }
        sc.close();
    }
}
