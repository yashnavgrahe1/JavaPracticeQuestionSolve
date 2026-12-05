import java.util.Scanner;

public class numAndPrint35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int num = sc.nextInt();
        int sum = 0;
        while (num != 0) {
            int rem = num % 10;
            sum = (sum * 10) + rem;
            num = num / 10;
        }
        int temp = sum;
        while (temp != 0) {
            int rem1 = temp % 10;
            switch (rem1) {
                case 0:
                    System.out.print("Zero" + " ");
                    break;
                case 1:
                    System.out.print("One" + " ");
                    break;
                case 2:
                    System.out.print("Two" + " ");
                    break;
                case 3:
                    System.out.print("Three" + " ");
                    break;
                case 4:
                    System.out.print("Four" + " ");
                    break;
                case 5:
                    System.out.print("Five" + " ");
                    break;
                case 6:
                    System.out.print("Six" + " ");
                    break;
                case 7:
                    System.out.print("Seven" + " ");
                    break;
                case 8:
                    System.out.print("Eight" + " ");
                    break;
                case 9:
                    System.out.print("Night" + " ");
                    break;
            }
            temp = temp / 10;
        }
        sc.close();
    }
}
