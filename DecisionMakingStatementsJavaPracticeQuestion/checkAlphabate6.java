import java.util.Scanner;

public class checkAlphabate6 {
    char a, z, A, Z, ch;

    void setValue(char a, char z, char A, char Z, char ch) {
        this.a = a;
        this.z = z;
        this.A = A;
        this.Z = Z;
        this.ch = ch;
    }

    boolean getValue() {
        while (a <= z || A <= Z) {
            if (ch == a || ch == A) {
                return true;
            }
            a++;
            A++;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Any alphabate is : ");
        char ch = sc.next().charAt(0);
        char a = 'a', z = 'z', A = 'A', Z = 'Z';
        checkAlphabate6 xyz = new checkAlphabate6();
        xyz.setValue(a, z, A, Z, ch);
        boolean res = xyz.getValue();

        if (res) {
            System.out.println("alphabate");
        } else {
            System.out.println("not alphabate");
        }
        sc.close();

    }
}
