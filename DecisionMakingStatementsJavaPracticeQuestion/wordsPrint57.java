import java.util.Scanner;

public class wordsPrint57 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number and print in words (1-5)  : ");
        int words = sc.nextInt();
        switch (words) {
            case 1:
                System.out.println("one");
                break;
            case 2:
                System.out.println("Two");
                break;
            case 3:
                System.out.println("Three");
                break;
            case 4:
                System.out.println("Four");
                break;
            case 5:
                System.out.println("Five");
                break;
            default:
                System.out.println("invalid User");
                break;
        }
        sc.close();
    }
}
