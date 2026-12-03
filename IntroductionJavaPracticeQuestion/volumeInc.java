import java.util.Scanner;

public class volumeInc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the org volume : ");
        int v1 = sc.nextInt();
        System.out.print("Enter the org volume : ");
        int v2 = sc.nextInt();
        if (v1 < v2) {
            int res = v2 - v1;
            System.out.println("The tv incresing vol by : " + res);
        } else {
            int res1 = v1 - v2;
            System.out.println("The tv incresing vol by : " + res1);
        }
        sc.close();
    }
}
