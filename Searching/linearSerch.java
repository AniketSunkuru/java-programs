import java.util.*;

public class linearSerch {
    public static int ls(String arr[],String key){
        for(int i=0;i<arr.length;i++){
            if(arr[i].equals(key)){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        String arr[]={"samosa","jalebi","chat"};
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter your key");
        String key=sc.next();
        int index=ls(arr,key);
        if(index==-1){
            System.out.println("Element not Found");
        }
        else{
            System.out.println("Element Found");
        }
    }
}
