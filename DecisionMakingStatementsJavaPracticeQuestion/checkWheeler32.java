import java.util.Scanner;

public class checkWheeler32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("number of vhicles : ");
        int twowheeler = sc.nextInt();
        System.out.print("number of wheels : ");
        int fourheeler = sc.nextInt();
        int totalnum = twowheeler + fourheeler;
        System.out.println("the total number of vhicles : " + totalnum);
        int totalNumOfWheels = ((twowheeler * 2) + (fourheeler * 4));
        System.out.println("the total number of wheels is : " + totalNumOfWheels);
        sc.close();
    }
}
