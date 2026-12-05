import java.util.Scanner;

public class largerDig {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int firstdig = num;
        int lastdig = num % 10;
        while (firstdig >= 10) {
            firstdig = firstdig / 10;
        }
        System.out.println("the first digit : " + firstdig);
        System.out.println("the second digit : " + lastdig);
        if (firstdig > lastdig) {
            System.out.println("the first digit larger : " + firstdig);
        } else {
            System.out.println("the second digit larger : " + lastdig);
        }
        sc.close();
    }
}
