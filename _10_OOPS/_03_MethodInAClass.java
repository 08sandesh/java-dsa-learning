package _10_OOPS;

public class _03_MethodInAClass {

    public static class Car {
        int seats;
        double length;
        String name;
        int torque;
        String type;

        void print(){
            System.out.println(seats+" "+length+" "+name+" "+torque+" "+type);
        }
    }
    public static void main(String[] args) {
        Car c1 = new Car();
        Car c2 = new Car();

        c1.seats = 7;
        c1.length = 8.12;
        c1.name = "Fortuner";
        c1.torque = 191;
        c1.type = "SUV";

        c2.seats = 2;
        c2.length = 4.12;
        c2.name = "Nano";
        c2.torque = 100;
        c2.type = "Microcar";

        c1.print();
        c2.print();
    }
}
