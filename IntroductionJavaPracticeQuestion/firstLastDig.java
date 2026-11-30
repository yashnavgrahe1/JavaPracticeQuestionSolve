import java.util.Scanner;

public class firstLastDig {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        int firstdig = num;
        int lastdig = num % 10;
        while (firstdig >= 10) {
            firstdig = firstdig / 10;
        }
        System.out.println("the first digit of number is : " + firstdig);
        System.out.println("the last digit of number is : " + lastdig);
        sc.close();
    }
}
