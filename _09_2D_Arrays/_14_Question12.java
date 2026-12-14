//  Pascal's triangle

package _09_2D_Arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class _14_Question12 {

    public static  List< List<Integer> > generate(int rows){
        List< List<Integer> > ans = new ArrayList<>();

        for(int i = 0; i < rows; i++) {
            ans.add(new ArrayList<Integer>());
            for(int j = 0; j <= i; j++) {
                if (i == j || j == 0) {
                    ans.get(i).add(1);
                }
                else {
                    ans.get(i).add(ans.get(i-1).get(j) + ans.get(i-1).get(j-1));
                }
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no. of rows : ");
        int rows = sc.nextInt();

        System.out.println(generate(rows));

        sc.close();
    }
}
