import java.util.Scanner;

public class VolumeTv46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the volume 1 : ");
        int vol1 = sc.nextInt();
        System.out.print("Enter the volume 2 : ");
        int vol2 = sc.nextInt();
        if (vol1 < vol2) {
            int res = vol2 - vol1;
            System.out.println("chef has volume incresing by : " + res);
        } else {
            int res = vol1 - vol2;
            System.out.println("chef has volume dicresing by : " + res);
        }
        sc.close();
    }
}
