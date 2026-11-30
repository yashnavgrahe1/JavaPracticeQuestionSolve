import java.util.Scanner;

public class divAndMod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Divident : ");
        int divident = sc.nextInt();
        System.out.print("Enter the Divisior : ");
        int divisior = sc.nextInt();

        int rem = divident % divisior;
        int que = divident / divisior;
        System.out.println("the remender is : " + rem);
        System.out.println("the Questiont is : " + que);
        sc.close();
    }
}
