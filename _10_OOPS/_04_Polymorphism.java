package _10_OOPS;

public class _04_Polymorphism {

    public static class Dog {
        void speak() {
            System.out.println("Bhau Bhau");
        }
    }

    public static class Cat {
        void speak() {
            System.out.println("Meow Meow");
        }
    }

    public static class Groot {
        void speak() {
            System.out.println("I am groot");
        }
    }

    public static class Human {
        void speak() {
            System.out.println("Hello");
        }
    }
    public static void main(String[] args) {
        Dog g = new Dog();
        Cat c = new Cat();
        Groot gr = new Groot();
        Human h = new Human();

        g.speak();
        c.speak();
        gr.speak();
        h.speak();
    }
}
