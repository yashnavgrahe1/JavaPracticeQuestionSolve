import java.util.Scanner;

public class grade27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your percentage : ");
        int per = sc.nextInt();
        String res = per >= 90 ? "Grade A"
                : per >= 80 ? "Grade B"
                        : per >= 70 ? "Grade C" : per >= 60 ? "Grade D" : per >= 40 ? "Grade E" : "Grade F";
        System.out.println("the Grade of result is : " + res);
        sc.close();
    }
}
