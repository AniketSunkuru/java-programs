import java.util.*;

//this program will not work, if all no are negative

// public class kadansSumSubArray {
//     public static void kadanes(int arr[]){
//         int maxSum=Integer.MIN_VALUE;
//         int currSum=0;

//         for(int i=0;i<arr.length;i++){
//             currSum=currSum+arr[i];
//             if(currSum<0){
//                 currSum=0;
//             }
//             maxSum = Math.max(currSum,maxSum);
//         }
//         System.out.println("THe MAximum Sum Is : "+maxSum);
//     }
//     public static void main(String[] args) {
//         int arr[]={-2,-3,-4,-1,-2,-1,5,-3};
//         kadanes(arr);
//     }
// }

class kadansSumSubArray{
    public static int maxSubArray(int[] nums) {
       int sum =0;
       int maxSum = Integer.MIN_VALUE;
       for(int i=0;i<nums.length;i++){
            sum = Math.max(nums[i],sum+nums[i]);
            maxSum = Math.max(sum,maxSum);
       }
       return maxSum;
    }
    public static void main(String args[]){
        int nums[] = {-2,-3,-4,-2,-5,-3};
        System.out.println(maxSubArray(nums));
    }
}