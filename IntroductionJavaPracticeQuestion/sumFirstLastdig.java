import java.util.Scanner;

public class sumFirstLastdig {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        int firstdig = num;
        int lastdig = num % 10;
        while (firstdig >= 10) {
            firstdig = firstdig / 10;
        }
        int sum = firstdig + lastdig;
        System.out.println("first dig : " + firstdig + " last dig : " + lastdig);
        System.out.println("The sum of first and last dig : " + sum);
        sc.close();
    }
}
