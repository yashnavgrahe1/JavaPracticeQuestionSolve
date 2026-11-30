import java.util.Scanner;

public class duckNum31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the duck number is : ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            int count = 0, temp = i, rem;
            while (temp != 0) {
                rem = temp % 10;
                if (rem == 0) {
                    count++;
                }
                temp = temp / 10;
            }
            if (count == 1) {
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
}
