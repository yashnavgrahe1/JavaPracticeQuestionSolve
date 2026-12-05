public class yearCount {
    public static void main(String[] args) {
        int days = 400;
        int year = days / 365;
        int temp = days % 365;
        int mon = temp / 30;
        int day = temp % 30;
        int week = 7 / day;
        System.out.println(year + " Years " + mon + " Months " + week + " Weeks " + day + " days ");

    }
}
