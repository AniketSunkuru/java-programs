// You are given an integer arraylist nums. A number x is lonely when it appears only once,
//and no adjacent numbers (i.e. x + 1 and x - 1) appear in the arraylist.

import java.util.*;

public class LonelyNumbers{
    //TC = 0(n**2) Worst case
    public static ArrayList<Integer> findLonelyNo(ArrayList<Integer> nums){
        ArrayList<Integer> result = new ArrayList<>();
        for(int i=0;i<nums.size();i++){
            int no = nums.get(i);
            if(Collections.frequency(nums,no) == 1 && !nums.contains(no+1) && !nums.contains(no-1) ){
                result.add(no);
            }
        }
        return result;
    }
    //TC = O(nlogn)
    public static ArrayList<Integer> LonelyNo(ArrayList<Integer> nums){
        Collections.sort(nums);//O(nlogn)
        ArrayList<Integer> result = new ArrayList<>();

        // The key insight: After sorting, a lonely number will have gaps around it!

        //Check the middle elements
        for(int i=1;i<nums.size()-1;i++){
            //if there is gap before and after the element
            if(nums.get(i-1)+1 < nums.get(i) && nums.get(i)+1 < nums.get(i+1)){
                result.add(nums.get(i));
            }
        }

        if(nums.size() == 1){
            result.add(nums.get(0));
        }

        //check first element
        if(nums.get(0)+1 < nums.get(1)){
            result.add(nums.get(0));
        }

         //check last element
         int n = nums.size();
        if(nums.get(n-2)+1 < nums.get(n-1)){
            result.add(nums.get(n-1));
        }
        return result;
    }
    public static void main(String args[]){
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(6);
        nums.add(5);
        nums.add(8);
        // ArrayList<Integer> result = findLonelyNo(nums);
        ArrayList<Integer> result = LonelyNo(nums);
        for(int i=0;i<result.size();i++){
            System.out.print(result.get(i) + " ");
        }
    }
}