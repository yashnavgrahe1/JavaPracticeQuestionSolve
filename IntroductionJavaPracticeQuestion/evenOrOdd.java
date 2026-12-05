import java.util.Scanner;

public class evenOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println("This is even number " + num);
        } else {
            System.out.println("this is odd number " + num);
        }
        sc.close();
    }
}
