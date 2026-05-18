public class LastOccurrence {
    public static int lastOccurrence(int arr[], int i, int key) {
        if (i == arr.length) {
            return -1;
        }
        //as we want the last occurance so will go to end first
        int isFound = lastOccurrence(arr, i + 1, key);

        if (isFound != -1) {
            return isFound;
        }
        if (arr[i] == key) {
            return i;
        }
        return -1;
    }
 
    public static void main(String[] args) {
        int nums[] = { 1, 6, 2, 7, 5, 2 };
        System.out.println(lastOccurrence(nums, 0, 2));
    }
}

// lastOccurrence(arr, 0, 2)
//   → lastOccurrence(arr, 1, 2)
//     → lastOccurrence(arr, 2, 2)
//       → lastOccurrence(arr, 3, 2)
//         → lastOccurrence(arr, 4, 2)
//           → lastOccurrence(arr, 5, 2)
//             → lastOccurrence(arr, 6, 2) → returns -1 (base case)
//           ← arr[5] == 2 → returns 5
//         ← restIndex = 5 → returns 5
//       ← restIndex = 5 → returns 5
//     ← restIndex = 5 → returns 5
//   ← restIndex = 5 → returns 5
// ← restIndex = 5 → returns 5
