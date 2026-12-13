//  Transpose of matrix in a new matrix

package _09_2D_Arrays;

public class _11_Question10 {
    public static void main(String[] args) {
        int[][] arr = {{2,8,3,4}, {7,2,1,6}, {5,5,4,1}, {3,1,8,2}};

        int row = arr.length, col = arr[0].length;
        int[][] arrTrans = new int[col][row];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arrTrans[j][i] = arr[i][j];
            }
        }

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                System.out.print(arrTrans[i][j] + " ");
            }
            System.out.println();
        }
        
    }
}
