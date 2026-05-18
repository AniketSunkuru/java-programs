import java.util.*;
// ques:use 2 lines to form a container that stores the maximum water (trapping water is diff from this ques)
public class MostWater{

    public static int storeWater(ArrayList<Integer> height){
        int maxWater = 0;
        // time complexity = O(n**2)
        // for(int i=0;i<height.size();i++){
        //     for(int j=i+1; j<height.size();j++){
        //         int ht = Math.min(height.get(i),height.get(j));
        //         int width = j-i;
        //         int currWater = ht*width;
        //         maxWater = Math.max(maxWater,currWater);
        //     }
        // }

        //2 pointer approach O(n)
        int left = 0;
        int right = height.size()-1;
        while(left<right){
            int ht = Math.min(height.get(left),height.get(right));
            int width = right-left;
            int curr = ht*width;
            maxWater = Math.max(maxWater,curr);

            if(height.get(left) < height.get(right)){
                left++;
            } else {
                right--;
            }

        }
        return maxWater;
    }

    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(8);
        list.add(6);
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(8);
        list.add(3);
        list.add(7);
        int storedWater = storeWater(list);
        System.out.println(storedWater);
    }
}