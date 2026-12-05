import java.util.Scanner;

public class EvenNum4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a  number is 1 to : ");
        int even = sc.nextInt();
        int i = 1;
        while (i <= even) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
            i++;
        }
        sc.close();
    }
}
