import java.util.*;

public class DiagonalSum {
    public static void DSum(int matrix[][]){
        int PrimaryDSum = 0;
        int SecondaryDSum = 0;

        //this code take's O(n^2) time complexcity

        // for(int i=0;i<matrix.length;i++){
        //     for(int j=0;j<matrix[0].length;j++){
        //         if(i == j){
        //             PrimaryDSum = PrimaryDSum +matrix[i][j];
        //         }
        //         else if(i+j == matrix.length-1){
        //             if(i != j){//if matrix length is odd
        //                 SecondaryDSum = SecondaryDSum +matrix[i][j];
        //             }
        //         }
        //     }
        // }


        // O(n) Time COmplexcity
        for(int i = 0;i<matrix.length;i++){
            PrimaryDSum += matrix[i][i];
           if(i != matrix.length-1-i){//j=matrix.length-1-i
             SecondaryDSum += matrix[i][matrix.length-1-i];
           }
        }

        System.out.println("The Sum of Primary Diagonal is " + PrimaryDSum);
        System.out.println("The Sum of Secondary Diagonal is " + SecondaryDSum);
        System.out.println("The Sum Of Diagonal Is : "+(PrimaryDSum+SecondaryDSum));
    }
    public static void main(String[] args) {
         int matrix[][] ={   {1,2,3,4},
                            {5,6,7,8},
                            {9,10,11,12},
                            {13,14,15,16}
                        };
        DSum(matrix);
    }
}
