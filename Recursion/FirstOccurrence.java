public class FirstOccurrence {
     public static int firstOccurrence(int arr[],int i,int key){
        //base case
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == key){
            return i;
        }
        return firstOccurrence(arr, i+1,key);
    }
    public static void main(String[] args) {
        int nums[] = {1,2,7,5,6};
        System.out.println(firstOccurrence(nums, 0,6));
    }
}
