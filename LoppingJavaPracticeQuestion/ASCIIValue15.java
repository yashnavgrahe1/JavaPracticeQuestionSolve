import java.util.Scanner;

public class ASCIIValue15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        while (i <= 127) {
            if (i < 32 || i == 127) {
                System.out.println(i + "=CTRL\t"); // Marks invisible control keys cleanly
            } else {
                System.out.println(i + "=" + (char) i + "\t");
            }

            // Move to a new line after every 8 items
            // if ((i + 1) % 8 == 0) {
            // System.out.println();
            // }
            i++;
        }
        sc.close();
    }

}
