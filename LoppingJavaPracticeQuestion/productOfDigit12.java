import java.util.Scanner;

public class productOfDigit12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        int pro = 1;
        while (num != 0) {
            int rem = num % 10;
            pro = pro * rem;
            num = num / 10;
        }
        System.out.println("The product of digit is : " + pro);
        sc.close();
    }
}
