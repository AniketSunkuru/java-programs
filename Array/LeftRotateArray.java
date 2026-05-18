//Given an integer array nums and a non-negative integer k,
// rotate the array to the left by k steps
public class LeftRotateArray {

    public void rotateArray(int[] nums, int k) {
        int n = nums.length;
        //if k is greater than length
        k = k%n;

        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
        reverse(nums,0,n-1);
    }
    public static void reverse(int nums[],int start,int end){
        while(end>start){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
    public static void main(String args[]){
        int nums[] = {1,2,3,4,5,6};
        LongestSubArray s = new LongestSubArray();

        s.rotateArray(nums,2);
        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i]+" ");
        }
    }
    

}

//for right rotate do reverse in this order
// reverse(nums,0,n-1);
// reverse(nums,0,k-1);
// reverse(nums,k,n-1);

            //note
//A valid sorted & rotated array can have at most one drop
// (place where arr[i] > arr[(i+1) % n])