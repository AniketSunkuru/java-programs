import java.util.*;

public class selectionSort {
    public static void sort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int minmumPos=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[minmumPos]>arr[j]){
                    minmumPos = j;
                }
            }
            int temp =arr[minmumPos];
            arr[minmumPos]=arr[i];
            arr[i]=temp;
        }

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[]={6,4,5,2,3};
        sort(arr);
    }
}
