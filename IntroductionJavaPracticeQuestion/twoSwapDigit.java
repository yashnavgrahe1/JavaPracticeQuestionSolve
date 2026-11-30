public class twoSwapDigit {
    public static void main(String[] args) {
        int a = 4;
        int b = 7;
        a = b + a;
        b = a - b;
        a = a - b;
        System.out.println("A : " + a + " B : " + b);
    }
}
