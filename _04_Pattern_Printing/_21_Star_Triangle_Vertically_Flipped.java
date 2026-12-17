//  Print the patttern
//     *
//    **
//   ***
//  ****

package _04_Pattern_Printing;

import java.util.Scanner;

public class _21_Star_Triangle_Vertically_Flipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        //  Method 1
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n; j++) {
                if ((i + j) > n) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println();

        //  Method 2 - more modular code
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n-i; j++) {
                System.out.print("  ");
            }
            for(int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();

        }
        sc.close();
    }
}
