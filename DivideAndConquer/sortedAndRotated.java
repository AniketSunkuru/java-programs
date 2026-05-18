public class sortedAndRotated {
//     //for a rotated array their should be one rotation point where arr[i] > arr[i+1]
//     public static int findTarget(int arr[] ,int target,int si,int ei){
//         while(si <= ei){
//              int mid = (si+ei)/2;
//             if(arr[mid] == target){
//                 return mid;
//             }
//             //left half is sorted
//             if(arr[si] <= arr[mid]){
//                 if(arr[si] <= target && target < arr[mid]){
//                     ei = mid-1;
//                 }
//                 else{
//                     si = mid+1;
//                 }
//             }
//             //Right half is sorted
//             else{
//                 if(arr[mid] < target && target <= arr[ei]){
//                     si = mid+1;
//                 }
//                 else{
//                     ei = mid-1;
//                 }
//             }
//         }
//         return -1;
//     }


    //using recursion
    public static int search(int arr[],int si,int ei,int target){
        if(si > ei){
            return -1;
        }
        int mid = si +(ei-si)/2;
        if(arr[mid] == target){
            return mid;
        }
        if(arr[si] <= arr[mid]){
            if(arr[si] <= target && target < arr[mid]){
               return search(arr, si, mid-1, target);
            }
            else{
                return search(arr, mid+1, ei, target);
            }
        }
        else{
            if(arr[mid] < target && target <=arr[ei]){
                return search(arr, mid+1, ei, target);
            }
            else{
                return search(arr, si, mid-1, target);
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {4,5,6,7,0,1,2};
        // System.out.println(findTarget(arr, 0, 0, arr.length-1));
        System.out.println(search(arr, 0, arr.length-1, 6));
    }
}
