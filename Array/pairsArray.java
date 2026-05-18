import java.util.*;

public class pairsArray {
    public static void pairs(int arr[]){
        int tp=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                System.out.print("("+i+","+j+")");
                tp++;//tp=(n(n-1))/2
            }
            System.out.println();
        }
        System.out.println("Total pairs :"+tp);
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        pairs(arr);
    }
}
