import java.util.Scanner;

public class primeNum21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the prime Number is : ");
        int primeNum = sc.nextInt();
        int i = 1, count = 0;
        while (i <= primeNum) {
            if (primeNum % i == 0 && primeNum % i == 0) {
                count++;
            }
            i++;
        }
        if (count == 2) {
            System.out.println("its prime num");
        } else {
            System.out.println("its not prime");
        }
        sc.close();
    }
}
