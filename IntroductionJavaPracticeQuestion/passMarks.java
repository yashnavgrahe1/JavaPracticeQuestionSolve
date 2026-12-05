import java.util.Scanner;

public class passMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the marks : ");
        int marks = sc.nextInt();
        if (marks >= 40) {
            System.out.println("pass");
        } else {
            System.out.println("Fail");
        }
        sc.close();
    }
}
