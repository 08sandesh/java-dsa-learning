package _10_OOPS;

class Students {  //  Encapsulation
    private int rollNo = 7;
    String name;
    double cgpa;

    void print() {
        System.out.println(rollNo+" "+name+" "+cgpa);
    }
    
    // public void pri() {
    //     print();
    // }

    int getRollNo() {  // getter
        return rollNo;
    }

    void setRollNo(int n) {  // setter
        rollNo = n;
    }
}

public class _05_PrivateKeyword {
    public static void main(String[] args) {
        Students s1 = new Students();

        // s1.rollNo = 1;  Error

        s1.print();

        System.out.println(s1.getRollNo());
        
        s1.setRollNo(12);
        
        System.out.println(s1.getRollNo());

    }
}
