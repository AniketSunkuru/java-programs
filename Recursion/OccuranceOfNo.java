public class OccuranceOfNo {
    public static void findoccurance(int nums[] ,int target,int i){
        if(i == nums.length){
            return ;
        }

        if(nums[i] == target){
            System.out.print(i+" ");
        }
        findoccurance(nums, target, i+1);
    }
    public static void main(String args[]){
        int nums[] = {3,2,4,5,6,2,7,2,2};
        findoccurance(nums, 2, 0);
    }
}       
