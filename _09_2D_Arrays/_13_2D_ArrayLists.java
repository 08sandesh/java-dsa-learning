package _09_2D_Arrays;

import java.util.ArrayList;

public class _13_2D_ArrayLists {
    public static void main(String[] args) {
        ArrayList< ArrayList<Integer> > arr = new ArrayList< ArrayList<Integer> >();

        //  adding ArrayList in ArrayList
        arr.add(new ArrayList<>());
        arr.add(new ArrayList<>());
        arr.add(new ArrayList<>());
        arr.add(new ArrayList<>());

        //  adding elements in ArrayList of ArrayList
        arr.get(0).add(1); arr.get(0).add(2); arr.get(0).add(3); arr.get(0).add(4);
        arr.get(1).add(5); arr.get(1).add(6); arr.get(1).add(7);
        arr.get(2).add(8);
        arr.get(3).add(9); arr.get(3).add(10); arr.get(3).add(11); arr.get(3).add(12); arr.get(3).add(13);

        //  setting elements
        arr.get(3).set(2,20); arr.get(0).set(2,18); arr.get(1).set(2,0);

        //  printing elements using for loop
        for(int i = 0; i < arr.size(); i++) {
            for(int j = 0; j < arr.get(i).size(); j++) {
                System.out.print(arr.get(i).get(j) + " ");
            }
            System.out.println();
        }

        System.out.println();
        
        //  printing elements using for each loop
        for (ArrayList<Integer> List : arr) {
            for (int ele : List) {
                System.out.print(ele + " ");
            }
            System.out.println();
        }

        System.out.println();

        System.out.println(arr);
    }
}