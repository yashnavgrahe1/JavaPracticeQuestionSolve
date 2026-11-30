import java.util.Scanner;

public class food61 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" 1 : Burger \n 2 : Pizza \n 3 : Pasta \n 4 : Sandwich");
        System.out.print("Enter your food to chouse them (1-4) : ");
        int choice = sc.nextInt();
        double newbal;
        switch (choice) {
            case 1:
                System.out.println("price of 1 burger is 120 rs");
                System.out.print("Enter the number of Burger you should have : ");
                int noOfBurger = sc.nextInt();
                newbal = noOfBurger * 120;
                System.out.println("Number of Burger is " + noOfBurger + "\ntotal price of burger is : " + newbal);
                break;
            case 2:
                System.out.println("price of 1 burger is 150 rs");
                System.out.print("Enter the number of pizza you should have : ");
                int noOfPizza = sc.nextInt();
                newbal = noOfPizza * 150;
                System.out.println("Number of pizza is " + noOfPizza + "\ntotal price of pizza is : " + newbal);

                break;
            case 3:
                System.out.println("price of 1 pasta is 300 rs");
                System.out.print("Enter the number of pasta you should have : ");
                int noOfPasta = sc.nextInt();
                newbal = noOfPasta * 300;
                System.out.println("Number of pasta is " + noOfPasta + "\ntotal price of pasta is : " + newbal);

                break;
            case 4:
                System.out.println("price of 1 sandwich is 200 rs");
                System.out.print("Enter the number of sandwich you should have : ");
                int noOfSandwich = sc.nextInt();
                newbal = noOfSandwich * 200;
                System.out
                        .println("Number of sandwich is " + noOfSandwich + "\ntotal price of sandwich is : " + newbal);
                break;
            default:
                System.out.println("Invalid User");
                break;
        }
        sc.close();
    }
}
