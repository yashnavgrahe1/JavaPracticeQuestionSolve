import java.util.Scanner;

public class vote12 {
    int age;

    void setage(int age) {
        this.age = age;
    }

    boolean getage() {
        return age >= 18;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age : ");
        int age = sc.nextInt();
        vote12 v = new vote12();
        v.setage(age);
        boolean res = v.getage();
        if (res) {
            System.out.println("you can vote");
        } else {
            System.out.println("you can't vote");
        }
        sc.close();
    }
}
