import java.util.Scanner;

public class swapFirstAndLastDig20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        int firstdig = num;
        int lastdig = num % 10;
        int temp = num / 10;
        int temp2 = temp;
        int midvalue = temp2 % 100;
        while (firstdig >= 10) {
            firstdig = firstdig / 10;
        }
        int res = (lastdig * 100) + midvalue;
        int res1 = (res * 10) + firstdig;
        System.out.println(res1);
        sc.close();
    }
}
