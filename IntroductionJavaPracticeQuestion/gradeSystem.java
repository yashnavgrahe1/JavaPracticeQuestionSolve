import java.util.Scanner;

public class gradeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is ");
        int marks = sc.nextInt();
        String res = (marks <= 50) ? "poor"
                : (marks <= 75) ? "avg" : (marks <= 90) ? "good" : (marks <= 100) ? "exelent" : "invalid";
        System.out.println("The grade is : " + res);
        sc.close();
    }
}
