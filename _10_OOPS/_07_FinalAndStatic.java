package _10_OOPS;

class Cricketer {
    // final String Country = "India";
    static String Country = "India";
    int runs;
    double avg;
}

public class _07_FinalAndStatic {
    public static void main(String[] args) {
        Cricketer p1 = new Cricketer();
        // p1.Country = "New Zealand";  Error

        p1.Country = "England";
        System.out.println(p1.Country);

        Cricketer.Country = "New Zealand";
        Cricketer p2 = new Cricketer();
        System.out.println(p2.Country);
    }
}
