package _10_OOPS;

public class _02_PassingClassesToMethods {

    public static class Car {
        int seats;
        double length;
        String name;
        int torque;
        String type;
    }

    public static void change(Car x1) {
        x1.seats = 5;
    }
    public static void main(String[] args) {
        Car c1 = new Car();

        c1.seats = 7;
        c1.length = 8.12;
        c1.name = "Fortuner";
        c1.torque = 191;
        c1.type = "SUV";

        System.out.println(c1.seats);
        change(c1);
        System.out.println(c1.seats);

        // Objects are passed by refrence in methods
    }
}
