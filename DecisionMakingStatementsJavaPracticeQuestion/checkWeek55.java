import java.util.Scanner;

public class checkWeek55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your week number : ");
        int week = sc.nextInt();
        switch (week) {
            case 1:
                System.out.println("monday");
                break;
            case 2:
                System.out.println("tuesday");
                break;
            case 3:
                System.out.println("wednesday");
                break;
            case 4:
                System.out.println("thusday");
                break;
            case 5:
                System.out.println("friday");
                break;
            case 6, 7:
                System.out.println("weekend");
        }
        sc.close();
    }
}
