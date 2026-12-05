import java.util.Scanner;

public class gradeMarks54 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("only used the report marks grade A B C D F");
        System.out.print("Enter your grade : ");
        char ch = sc.next().charAt(0);
        switch (ch) {
            case 'A', 'a':
                System.out.println("Excellent");
                break;
            case 'B', 'b':
                System.out.println("Good");
                break;
            case 'C', 'c':
                System.out.println("Average");
                break;
            case 'D', 'd':
                System.out.println("poor");
                break;
            case 'F', 'f':
                System.out.println("Fail");
                break;
            default:
                System.out.println("Invalid User");
        }
        sc.close();
    }
}
