package _10_OOPS;

public class _01_UserDefinedDataType {

    public static class Student {
        String name;
        int rollNo;
        double cgpa;
    }
    public static void main(String[] args) {

        Student s1 = new Student();  // Declaration
        s1.name = "Sandesh";
        s1.rollNo = 7;
        s1.cgpa = 8.55;

        Student s2 = new Student();
        s2.name = "Kalpesh";
        s2.rollNo = 5;
        s2.cgpa = 9.88;

        System.out.println(s1.name + " " + s2.rollNo + " " + s1.cgpa);
        System.out.println(s2.name + " " + s2.rollNo + " " + s2.cgpa);

        // Here Student is a class and s1,s2 are objects
        // Classes - blueprint
        // Objects - real worls entity
    }
}
