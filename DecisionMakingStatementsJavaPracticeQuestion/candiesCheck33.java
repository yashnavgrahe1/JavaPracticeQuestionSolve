import java.util.Scanner;

public class candiesCheck33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of candies are buying : ");
        int num = sc.nextInt();
        int numOfCandies = 10;
        int res = numOfCandies - num;
        System.out.println("the sold of candies : " + num);
        if (res >= 5) {
            System.out.println("the number of candies left : " + res);
        } else {
            System.out.println("Invalid user");
        }
        sc.close();
    }
}
