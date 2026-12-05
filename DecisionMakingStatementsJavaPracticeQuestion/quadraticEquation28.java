public class quadraticEquation28 {
    public static void main(String[] args) {
        int a = 8;
        int b = -4;
        int c = -2;
        int D = ((b) * (b)) - (4 * (a) * (c));
        double root1 = (-b + Math.sqrt(D)) / (2 * a);
        double root2 = (-b - Math.sqrt(D)) / (2 * a);
        System.out.println("the plus value is : " + root1 + "\nthe plus value is : " + root2);

    }
}
