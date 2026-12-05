import java.util.Scanner;

public class timeConvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Second : ");
        int sec = sc.nextInt();
        int hr = sec / 3600;
        int temp = sec % 3600;
        int min = temp / 60;
        int sec1 = temp % 60;
        System.out.println(hr + " Hr " + min + " Min " + sec1 + " sec ");
        sc.close();
    }
}
