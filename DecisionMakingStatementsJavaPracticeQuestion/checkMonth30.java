import java.util.Scanner;

public class checkMonth30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("write a month number is : ");
        int mon = sc.nextInt();
        if (1 == mon || 3 == mon || 5 == mon || 7 == mon || 8 == mon || 10 == mon || 12 == mon) {
            System.out.println("this is 31 days ");
        } else if (2 == mon) {
            System.out.println("this is 28 or 29 days ");
        } else {
            System.out.println("this is 30 days ");
        }
        sc.close();
    }
}
