import java.util.Scanner;

public class sumOfFirstOrLast19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        int firstdig = num;
        int lastdig = num % 10;
        while (firstdig >= 10) {
            firstdig = firstdig / 10;
        }
        System.out.println("the firstdig : " + firstdig + "\n The Lastdig : " + lastdig);
        int sum = firstdig + lastdig;
        System.out.println("the sum of the number is : " + sum);
        sc.close();
    }
}
