import java.util.*;

public class TransposeMatrix {
    public static int[][] Transpose(int matrix[][]){
   
    int transpose[][] = new  int[matrix[0].length][matrix.length];
        for(int i=0;i<matrix.length;i++){
            for(int j=0 ; j<matrix[0].length ; j++){
                transpose[j][i] = matrix[i][j];
            }
        }
        return transpose;
    }

    public static void printMatrix(int matrix[][]){
            for(int i=0;i<matrix.length;i++){
                for(int j=0 ; j<matrix[0].length ; j++){
                    System.out.print(matrix[i][j] +" ");
                }
                 System.out.println();
            }
        }
    
    public static void main(String[] args) {
        int matrix[][] = {
                            {1,4,9},
                            {11,4,3}
                            // {2,2,3}
        };

        
        printMatrix(matrix);

        int transpose[][] = Transpose(matrix);

        System.out.println("Transpose Matrix IS: ");
        printMatrix(transpose);

    }
}


