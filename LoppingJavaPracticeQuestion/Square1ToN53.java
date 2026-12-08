import java.util.Scanner;

public class Square1ToN53 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is (1-N) : ");
        int num = sc.nextInt();
        int i = 1;
        while (i <= num) {
            int j = 1, temp = i, sq = 1;
            while (j <= 2) {
                sq = sq * temp;
                j++;
            }
            i++;
            System.out.print(sq + " ");
        }
        sc.close();
    }
}
