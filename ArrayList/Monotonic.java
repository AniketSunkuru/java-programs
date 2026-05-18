// An Arraylist is monotonic if it is either monotone increasing or monotone decreasing

// An Arraylist nums is monotone increasing if for all i <= j, nums.get(i) <= nums.get(j).AnArraylist nums is
//  monotone decreasing if for all i <= j, nums.get(i) >= nums.get(j).
import java.util.*;

public class Monotonic{
    public static Boolean isMonotonic(ArrayList<Integer> list ){
       Boolean increasing = true;
       Boolean decreasing = true;

       for(int i=0;i<list.size()-1;i++){
            if(list.get(i) < list.get(i+1)){
                decreasing = false;
            }
            if(list.get(i) > list.get(i+1)){
                increasing = false;
            }
       }
       return increasing || decreasing;
    }
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(2);
        System.out.println(isMonotonic(list));
    }
}
