import java.util.Scanner;

public class einstein51 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the iQ of chef : ");
        int iq = sc.nextInt();
        int afterStudyMusic = iq + 7;
        if (afterStudyMusic >= 170) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
        sc.close();
    }
}
