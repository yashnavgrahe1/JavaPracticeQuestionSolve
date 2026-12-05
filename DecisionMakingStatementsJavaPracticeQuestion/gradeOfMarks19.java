import java.util.Scanner;

public class gradeOfMarks19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number is : ");
        int marks = sc.nextInt();
        String res = marks >= 90 ? "Excellent"
                : marks >= 75 ? "Good" : marks >= 50 ? "Average" : "Poor";
        System.out.println("The result in grade base : " + res);
        sc.close();
    }
}
