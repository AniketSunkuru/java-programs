import java.util.*;

public class searchKey {
    public static void search(int matrix[][],int key){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
              if (matrix[i][j] == key ){
                System.out.println("Key found At "+ "("+i+","+j+")");
              }
            }
           
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int matrix[][] = new int[3][3];

        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        search(matrix, 4);
        
    }
}
