import java.util.*;

public class stairCaseSearch {
    public static boolean search(int matrix[][],int key){
       
        //  int row = 0 , col = matrix[0].length-1;

        // //  If starting from 40

        // while(row < matrix.length && col >= 0){
        //     if(matrix[row][col] == key){
        //         System.out.println("Element found At Index (" +row+","+col+")");
        //         return true;
        //     }
        //     else if(matrix[row][col] > key){
        //          col --;
        //     }
        //     else{
        //         row++;
        //     }
        // }   
        // System.out.println("Element Not Found");
        // return false;


        // If Starting from Element 32
        int row = matrix.length-1, col = 0;
        while(row >= 0 && col < matrix[0].length){
            if(matrix[row][col] == key){
                System.out.println("Element found At Index (" +row+","+col+")");
                return true;
            }
            else if(key > matrix[row][col]){
                col++;
            }
            else{
                row--;
            }
        }

        System.out.println("Element Not Found");
        return false;

    }
    public static void main(String[] args) {
        int matrix[][] = {
                            {10,20,30,40},
                            {15,25,35,45},
                            {27,29,37,48},
                            {32,33,39,50}
        };
        search(matrix, 50);
    }
}
