import java.util.*;

public class binarySearch {
    public static int BS(int arr[],int key){
        int start=0;
        int end=arr.length-1;
        for(int i=0;i<=arr.length-1;i++){
            int mid =(start+end)/2;
            if(arr[mid]==key){
               return mid;
            }
            else{
                if(key>arr[mid]){
                    start =mid+1;
                }
                else{
                    end = mid-1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10,12,14};
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter The key :");
        int key =sc.nextInt();
        System.out.println("key Found At Index "+BS(arr, key));
        
    }
}
