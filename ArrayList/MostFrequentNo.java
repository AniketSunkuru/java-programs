// This problem is basically asking: “After a specific number (key), 
// which number appears most often immedia tely next in the array?

import java.util.*;


public class MostFrequentNo {
    public static int mostFrequentNo( ArrayList<Integer> nums , int key){
        int largest = 0;
        for(int i =0;i<nums.size();i++){
            largest = Math.max(largest,nums.get(i));
        }
        int count[] = new int[largest+1];
        for(int i=0;i<nums.size();i++){
            if(nums.get(i) == key){
                count[nums.get(i+1)]++;
            }
        }
            
        int maxCount = 0;
        for(int i=0;i<count.length;i++){
            if(count[i] > maxCount){
                maxCount = count[i];
                return i;
            }
        }
        return 0;
    }
     public static void main(String args[]){
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(90);
        nums.add(200);
        nums.add(1);
        nums.add(100);
        System.out.println(mostFrequentNo(nums,1));
    }
}