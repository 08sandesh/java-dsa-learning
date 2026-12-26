package _10_OOPS;

public class _06_Constructors {

    public static class Car {
        int seats;
        String name;
        double length;

        Car() {   // Default Constructor

        }

        Car (int s, String n, double l) {   // Parameterized Constructor
            seats = s;
            name = n;
            length = l;
        }
        Car (int s, double l, String n) {
            seats = s;
            name = n;
            length = l;
        }
        Car (double length, String name, int seats) {  // this keyword
            this.length = length;
            this.name = name;
            this.seats = seats;
        }

        void display() {
            System.out.println(seats+" "+name+" "+length);
        }

    }
    public static void main(String[] args) {
        Car c1 = new Car(7, "Fortuner", 4.1);
        c1.display();
        
        Car c2 = new Car(4, 3.2, "Rolls Royce");  // Order matters
        c2.display();

        Car c3 = new Car(3.5, "Thar", 4);
        c3.display();
    }
}
