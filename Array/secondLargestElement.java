class Solution {
   public static int secondLargestElement(int arr[]){
    int largestElement =Integer.MIN_VALUE;
    int secondLargest = Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
       largestElement  =Math.max(largestElement,arr[i]);
    }
    // return largestElement;
    for(int i=0;i<arr.length;i++){
        if(arr[i] > secondLargest && arr[i]!= largestElement){
            secondLargest = arr[i];
        }
    }
    return secondLargest;
   }
   public static void main(String args[]){
    int arr[] = {2,5,1,82};
    System.out.println(secondLargestElement(arr));
   }
}