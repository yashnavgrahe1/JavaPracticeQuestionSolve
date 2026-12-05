import java.util.Scanner;

public class reversenNum2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int i = 1;
        while (num >= i) {
            System.out.println(num);
            num--;
        }
        sc.close();
    }
}
