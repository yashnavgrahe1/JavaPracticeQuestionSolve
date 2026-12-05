import java.util.Scanner;

public class basicSal14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the basic sallary : ");
        int bsal = sc.nextInt();
        System.out.println("Enter the basic sallary : ");
        int hra = sc.nextInt();
        System.out.println("Enter the basic sallary : ");
        int da = sc.nextInt();
        if (bsal <= 10000) {
            int reshra = (hra * bsal) / 100;
            int resda = (da * bsal) / 100;
            int grosssal = bsal + reshra + resda;
            System.out.println("the gross sallary is : " + grosssal);
        } else if (bsal <= 20000) {
            int reshra = (hra * bsal) / 100;
            int resda = (da * bsal) / 100;
            int grosssal = bsal + reshra + resda;
            System.out.println("the gross sallary is : " + grosssal);
        } else if (bsal > 20000) {
            int reshra = (hra * bsal) / 100;
            int resda = (da * bsal) / 100;
            int grosssal = bsal + reshra + resda;
            System.out.println("the gross sallary is : " + grosssal);
        }
        sc.close();
    }
}
