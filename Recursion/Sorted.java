public class Sorted {
    public static boolean isSorted(int arr[],int i){
        //base case
        if(i == arr.length-1){
            return true;
        }
        if(arr[i] >arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }
    public static void main(String[] args) {
        int nums[] = {1,2,7,5,6};
        System.out.println(isSorted(nums, 0));
    }
}
