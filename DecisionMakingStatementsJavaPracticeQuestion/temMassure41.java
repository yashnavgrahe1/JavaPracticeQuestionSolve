import java.util.Scanner;

public class temMassure41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the temprature : ");
        int temp = sc.nextInt();
        if (0 >= temp) {
            System.out.println("freezing");
        } else if (temp >= 1 && temp < 20) {
            System.out.println("cold");
        } else if (temp >= 20 && temp < 35) {
            System.out.println("warm");
        } else if (35 <= temp) {
            System.out.println("hot");
        }
        sc.close();
    }
}
