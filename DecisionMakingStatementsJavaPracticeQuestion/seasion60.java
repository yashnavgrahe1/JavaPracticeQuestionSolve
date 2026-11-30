import java.util.Scanner;

public class seasion60 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the seasion (1-4) : ");
        int seasion = sc.nextInt();
        switch (seasion) {
            case 1, 2, 3:
                System.out.println("Spring");
                break;
            case 4, 5, 6:
                System.out.println("summar");
                break;
            case 7, 8, 9:
                System.out.println("Autumn");
                break;
            case 10, 11, 12:
                System.out.println("winter");
                break;
        }
        sc.close();
    }
}
