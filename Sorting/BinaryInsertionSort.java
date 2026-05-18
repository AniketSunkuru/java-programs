class BinaryInsertionSort {

    // Binary search to find position where current should be inserted
    public static int binarySearch(int nums[], int current, int low, int high) {
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (current == nums[mid]) {
                return mid + 1;
            } else if (current > nums[mid]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low; // insertion point
    }

    public static void InsertionSort(int nums[]) {
        for (int i = 1; i < nums.length; i++) {
            int current = nums[i];
            int prev = i - 1;

            // Find insertion index using binary search
            int loc = binarySearch(nums, current, 0, prev);

            // Shift elements to the right to make space for current
            while (prev >= loc) {
                nums[prev + 1] = nums[prev];
                prev--;
            }

            nums[prev + 1] = current;
        }

        // Print the sorted array
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        // In Insertion Sort, at each iteration i, 
        // the subarray nums[0..i-1] is already sorted. due to which binary sort works
        int nums[] = {7, 4, 1, 5, 3};
        InsertionSort(nums);
    }
}
