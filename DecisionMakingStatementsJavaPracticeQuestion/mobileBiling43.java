import java.util.Scanner;

public class mobileBiling43 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the minutes : ");
        int min = sc.nextInt();
        if (min >= 1 && min <= 100) {

            System.out.println("charges of mobile minutes : 199");
        } else if (min >= 101 && min <= 300) {
            int temp = min - 100;
            int temp2 = temp * 1;
            System.out.println("199 is 100 range and above the extra rs is 1 : " + temp2);
            int res = temp2 + 199;
            System.out.println("the final bill is : " + res);
        } else if (min >= 301 && min <= 500) {
            int temp = min - 100;
            double temp2 = temp * 1.5;
            System.out.println("199 is 100 range and above the extra rs is 1.5 : " + temp2);
            double res = temp2 + 199;
            System.out.println("the final bill is : " + res);
        } else {
            int temp = min - 100;
            double temp2 = temp * 2;
            System.out.println("199 is 100 range and above the extra rs is 2 : " + temp2);
            double res = temp2 + 199;
            System.out.println("the final bill is : " + res);
        }
        sc.close();
    }
}
