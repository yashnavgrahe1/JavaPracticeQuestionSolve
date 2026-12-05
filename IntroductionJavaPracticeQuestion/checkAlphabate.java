import java.util.Scanner;

public class checkAlphabate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the character is : ");
        char ch = sc.next().charAt(0);
        boolean res = false;
        char a = 'a';
        char z = 'z';
        char A = 'A';
        char Z = 'Z';
        while (a <= z || A <= Z) {
            if (a == ch || A == ch) {
                res = true;
                break;
            }
            a++;
            A++;
        }
        if (res) {
            System.out.println("alphabate");
        } else {
            System.out.println("not alphabate");
        }
        sc.close();
    }
}
