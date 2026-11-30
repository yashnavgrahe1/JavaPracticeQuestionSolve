import java.util.Scanner;

public class middleNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number A : ");
        int a = sc.nextInt();
        System.out.print("Enter the number B : ");
        int b = sc.nextInt();
        System.out.print("Enter the number C : ");
        int c = sc.nextInt();
        while (a <= b) {
            if (a == c) {
                System.out.println("the number is lies between A or B : " + c);
            }
            a++;
        }
        sc.close();
    }
}
