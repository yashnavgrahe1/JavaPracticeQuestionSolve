import java.util.Scanner;

public class friendCheck50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the alredy enroled friends : ");
        int alredy = sc.nextInt();
        System.out.print("the maximum sets of course : ");
        int maxSetOfCourse = sc.nextInt();
        System.out.print("Enter the number of friends : ");
        int groupOfFriend = sc.nextInt();
        int temp = maxSetOfCourse - alredy;
        if (temp >= groupOfFriend) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
        sc.close();
    }
}
