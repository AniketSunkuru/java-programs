//Given an array nums containing n distinct numbers in the range [0, n], return the only
// number in the range that is missing from the array.
public class findMissingNo {
    public static int misssingNo(int nums[]){
        int XOR = 0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            XOR = XOR ^(i^nums[i]);
        }
        return XOR^n;
    }
    public static void main(String[] args) {
        int nums[] = {1,2,3};
        System.out.println("THe missing no is "+misssingNo(nums));
    }
}
