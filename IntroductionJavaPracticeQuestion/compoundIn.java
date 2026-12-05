public class compoundIn {
    public static void main(String[] args) {
        double prin = 2000;
        double rate = 10;
        double time = 2;
        double totalamount = prin * Math.pow((1.0 + rate / 100.0), time);
        double res = totalamount - prin;
        System.out.println("The compound intrest is : " + res);

    }
}
