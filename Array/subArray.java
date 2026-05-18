import java.util.*;

public class subArray {
    public static void sub(int arr[]) {
        int ts = 0;
        int minSum=Integer.MAX_VALUE;
        int maxSum=Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int start = i;
            for (int j = i; j < arr.length; j++) {
                int end = j;
                int sum = 0;

                for (int k = start; k <= end; k++) {
                    System.out.print(arr[k] + " ");
                    sum += arr[k]; 
                }

                System.out.print("  Sum of the SubArray: " + sum);
                System.out.println();
                if(minSum>sum){
                    minSum=sum;
                } 
                if(maxSum<sum){
                    maxSum=sum;
                }

                ts++; // count total subarrays
            }
            System.out.println();
        }

        System.out.println("Total Subarrays: " + ts);
        System.out.println("minimum Sum Is  " + minSum);
        System.out.println("maximum Sum Is  " + maxSum);
    }

    public static void main(String args[]) {
        int arr[] = {2, 4, 6, 8, 10};
        sub(arr);
    }
}
