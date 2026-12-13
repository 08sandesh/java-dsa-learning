// Print the pattern
// 1
// 1 3
// 1 3 5
// 1 3 5 7

package _04_Pattern_Printing;

import java.util.Scanner;

public class _20_Odd_Number_Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n : ");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {
            int a = 1;
            for(int j = 1; j <= i; j++) {
                System.out.print(a + " ");
                a += 2;
            }
            System.out.println();
        }

        sc.close();
    }
}
