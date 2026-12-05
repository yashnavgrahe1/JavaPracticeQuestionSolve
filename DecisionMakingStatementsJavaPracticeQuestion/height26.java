import java.util.Scanner;

public class height26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your height : ");
        float hei = sc.nextFloat();
        if (hei <= 150.0) {
            System.out.println("The person is Dwarf");
        } else if (hei >= 150.0 && hei <= 165.0) {
            System.out.println("The person is of average height");
        } else if (hei >= 165.0 && hei <= 195.0) {
            System.out.println("The person is taller");
        } else {
            System.out.println("invalid");
        }
        sc.close();
    }
}
