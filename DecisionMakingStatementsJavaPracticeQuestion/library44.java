import java.util.Scanner;

public class library44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the library days : ");
        int day = sc.nextInt();
        if (day >= 1 && day <= 5) {
            int res = day * 2;
            System.out.println("the charges of 1 day is 2 is : " + res);
            System.out.println("membership : Active");
        }
        if (day >= 6 && day <= 10) {
            int res = day * 3;
            System.out.println("the charges of 1 day is 3 is : " + res);
            System.out.println("membership : Active");
        }
        if (day >= 11 && day <= 30) {
            int res = day * 5;
            System.out.println("the charges of 1 day is 5 is : " + res);
            System.out.println("membership : Active");
        } else {
            System.out.println("fine is : 500");
            System.out.println("membership cancel ");
        }
        sc.close();
    }
}
