import java.util.Scanner;

public class cabService45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your cab 1st price : ");
        int cab1 = sc.nextInt();
        System.out.print("enter your cab 2nt price : ");
        int cab2 = sc.nextInt();
        if (cab1 < cab2) {
            System.out.println("first cab");
        } else {
            System.out.println("second cab");
        }
        sc.close();
    }
}
