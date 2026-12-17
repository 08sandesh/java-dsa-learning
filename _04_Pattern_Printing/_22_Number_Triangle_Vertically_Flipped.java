//  Print the patttern
//     1
//    12
//   123
//  1234

package _04_Pattern_Printing;

import java.util.Scanner;

public class _22_Number_Triangle_Vertically_Flipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter n : ");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n-i; j++){
                System.out.print("  ");
            }

            for(int k = 1; k <= i; k++){
                System.out.print(k + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
