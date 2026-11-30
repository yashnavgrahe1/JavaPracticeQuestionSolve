import java.util.Scanner;

public class findFactors17 {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the factor number : ");
      int fac = sc.nextInt();
      int i = 1;
      while (i <= fac) {
         if (fac % i == 0) {
            System.out.println(i);
         }
         i++;
      }
      sc.close();
   }
}
