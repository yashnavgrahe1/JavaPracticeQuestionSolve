import java.util.Scanner;

public class sallaryHike42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("basic sallary : ");
        int sal = sc.nextInt();
        System.out.print("Year of service : ");
        int service = sc.nextInt();
        System.out.print("performance rating : ");
        int rating = sc.nextInt();
        int res;
        int org = sal;
        if (rating >= 4 && service >= 4) {
            res = ((sal * 20) / 100);
            System.out.println("the sallary hike 20% is : " + res);
            int res1 = org + res;
            System.out.println("after adding that this sallary in month : " + res1);
        } else if (rating >= 3) {
            res = ((sal * 10) / 100);
            System.out.println("after the sallary hike 10% is : " + res);
            int res1 = org + res;
            System.out.println("after adding that this sallary in month : " + res1);
        } else {
            res = ((sal * 5) / 100);
            System.out.println("after the sallary hike 5% is : " + res);
            int res1 = org + res;
            System.out.println("after adding that this sallary in month : " + res1);
        }
        sc.close();
    }
}
