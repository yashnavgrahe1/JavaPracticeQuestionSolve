import java.util.Scanner;

public class commision40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your sales Amout : ");
        int sale = sc.nextInt();
        double res;
        if (sale < 5000) {
            res = (sale * 2) / 100;
            System.out.println("The comission of 2% is your sales : " + res);
        } else if (sale >= 5000 && sale <= 10000) {
            res = (sale * 5) / 100;
            System.out.println("The comission of 5% is your sales : " + res);
        } else {
            res = (sale * 10) / 100;
            System.out.println("The comission of 10% is your sales : " + res + " Rs.pesa");
        }
        sc.close();
    }
}
