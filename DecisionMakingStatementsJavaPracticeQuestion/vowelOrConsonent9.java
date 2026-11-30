import java.util.Scanner;

public class vowelOrConsonent9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the character is : ");
        char ch = sc.next().charAt(0);
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println("its vowel");
        } else {
            System.out.println("its consonent");
        }
        sc.close();
    }
}
