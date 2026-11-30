import java.util.Scanner;

public class chackPriceOfEachNotes25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the amount : ");
        int value = sc.nextInt();
        int rem, mod = 0, temp, temp2;
        if (value > 500) {
            rem = value / 500;
            System.out.println("500 notes : " + rem);
            mod = value % 500;
        }
        temp = mod;
        while (temp != 0) {
            if (temp >= 200) {
                temp2 = temp / 200;
                System.out.println("200 notes : " + temp2);
                temp = temp % 200;
            } else if (temp >= 100) {
                temp2 = temp / 200;
                System.out.println("100 notes : " + temp2);
                temp = temp % 100;
                break;
            } else if (temp >= 50) {
                temp2 = temp / 200;
                System.out.println("50 notes : " + temp2);
                temp = temp % 50;
            } else if (temp >= 20) {
                temp2 = temp / 20;
                System.out.println("20 notes : " + temp2);
                temp = temp % 20;
            } else if (temp >= 10) {
                temp2 = temp / 10;
                System.out.println("10 notes : " + temp2);
                temp = temp % 10;
            } else if (temp >= 5) {
                temp2 = temp / 5;
                System.out.println("5 notes : " + temp2);
                temp = temp % 5;
            } else if (temp >= 2) {
                temp2 = temp / 2;
                System.out.println("2 notes : " + temp2);
                temp = temp % 2;
            } else if (temp >= 1) {
                temp2 = temp / 1;
                System.out.println("1 notes : " + temp2);
                temp = temp % 1;
            }
        }
        sc.close();
    }
}
