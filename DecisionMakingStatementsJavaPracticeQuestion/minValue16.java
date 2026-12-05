import java.util.Scanner;

public class minValue16 {
    int num1, num2;

    void setValue(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    void getValue() {
        if (num1 < num2) {
            System.out.println("the min value is :" + num1);
        } else {
            System.out.println("the min value is : " + num2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the num1 is : ");
        int num1 = sc.nextInt();
        System.out.print("Enter the num1 is : ");
        int num2 = sc.nextInt();
        minValue16 min = new minValue16();
        min.setValue(num1, num2);
        min.getValue();
        sc.close();
    }
}
