//Given a non-empty array of integers nums, every element 
//appears twice except for one. Find that single one.
class findSingleNo {
    public int singleNumber(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }
        return xor;
    }

    public static void main(String[] args) {
        findSingleNo s = new findSingleNo();
        int[] nums = {4, 1, 2, 1, 2};
        System.out.println(s.singleNumber(nums)); // Output: 4
    }
}
