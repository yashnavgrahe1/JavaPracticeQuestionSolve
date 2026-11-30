import java.util.Scanner;

public class pnzNum4 {
    int a;

    void number(int num) {
        this.a = num;
    }

    void pnz() {
        if (a > 0) {
            System.out.println("positive");
        } else if (a < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number a : ");
        int num = sc.nextInt();
        pnzNum4 res = new pnzNum4();
        res.number(num);
        res.pnz();
        sc.close();
    }
}