//Example 1:Input:nums = [4,  5, 6, 7, 0, 1, 2], target = 0 Output:   4 
// Example 2:Input:nums = [4,  5, 6, 7, 0, 1, 2], target = 3 Output:   -1 

public class RotationArraySearch {
    public static int Search(int arr[],int target){
        int left = 0 ,right = arr.length -1;

        while(right>=left){
            int mid = (left+right)/2;

            if(arr[mid]==target)
                return mid;

            //check if left half is sorted
            if(arr[mid] >= arr[left]){
                //Target in left half
                if(target>=arr[left] && target<arr[mid]){
                    right = mid-1;
                }//Target in right half(unsorted part)
                else{
                    left = mid+1;
                }
            }
             // right half is sorted
            else{
                //Target in right half
                if(target>arr[mid] && target<=arr[right]){
                    left = mid+1;
                }
                else{
                    right = mid-1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println(Search(new int[]{4,5,6,7,0,1,2}, 0));
        System.out.println(Search(new int[]{4,5,6,7,0,1,2}, 2));
    }
}
