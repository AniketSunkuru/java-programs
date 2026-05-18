import java.util.*;

public class DuplicateElement {
    public static boolean duplicate(int arr[]){
    
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    return true;
                }
            }
        }
      return false;
    }
    public static void main(String[] args) {
        int arr[]={2,2,3,3,3,3,4};
        System.out.println(duplicate(arr));
    }
}
