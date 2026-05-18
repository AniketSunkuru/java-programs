class LongestSubArray {
    public int longestSubarray(int[] nums, int k) {
       
        int start, end;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
        //we have to declare sum inside loop  
             int sum = 0;
            start = i;
            for (int j = i; j < nums.length; j++) {
                end = j;
                sum += nums[j];
                if (sum == k) {
                    maxLen = Math.max(maxLen, end - start + 1);
                }
            }
        }
        return maxLen;
    }

    public static void main(String args[]) {
        int nums[] = { 10, 5, 2, 7, 1, 9 };
        LongestSubArray s = new LongestSubArray();
        System.out.println("THe length is : " + s.longestSubarray(nums, 15));
    }
}

//sum should be inside outerloop
// i=0 → j=0: sum=1
//      j=1: sum=3 ✅
//      j=2: sum=6 ❌
// i=1 → j=1: sum=8 ← wrong! (should reset to 0)