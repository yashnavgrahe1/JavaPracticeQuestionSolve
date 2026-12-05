import java.util.Scanner;

public class passOrFail18 {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the marks is : ");
      int marks = sc.nextInt();
      if (marks >= 40) {
         System.out.println("pass");
      } else {
         System.out.println("fail");
      }
      sc.close();
   }
}
