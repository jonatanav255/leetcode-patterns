import java.util.*;

/**
 * PATTERN 5: CYCLIC SORT
 *
 * WHEN TO USE:
 * - Array contains numbers in a given range (usually 1 to n or 0 to n)
 * - Need to find missing/duplicate numbers
 * - Want O(n) time and O(1) space
 * - Keywords: "1 to n", "find missing", "find duplicate"
 *
 * HOW IT WORKS:
 * - Each number should be at index = number - 1 (for 1 to n)
 * - Or at index = number (for 0 to n)
 * - Iterate through array and place each number at correct index
 * - After sorting, missing numbers will have wrong values at their indices
 *
 * KEY INSIGHT:
 * - If array has n elements with range [1, n], each index i should contain i+1
 * - Use swap to place elements at correct positions
 *
 * TIME COMPLEXITY: O(n) - each element swapped at most once
 * SPACE COMPLEXITY: O(1) - in-place sorting
 */
public class Pattern5_CyclicSort {

    // ==================== EXAMPLE 1: Cyclic Sort (Base Pattern) ====================
    /**
     * Problem: Sort array containing numbers 1 to n.
     *
     * Input: [3, 1, 5, 4, 2]
     * Output: [1, 2, 3, 4, 5]
     *
     * APPROACH:
     * - Number 'n' should be at index 'n-1'
     * - Keep swapping until current position has correct number
     */
    public static void cyclicSort(int[] nums) {
        int i = 0;

        while (i < nums.length) {
            // Calculate correct index for current number
            int correctIndex = nums[i] - 1;

            // If number is not at correct position, swap it
            if (nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                // Number is at correct position, move to next
                i++;
            }
        }
    }

    /**
     * Helper: Swap two elements
     */
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // ==================== EXAMPLE 2: Find Missing Number ====================
    /**
     * Problem: Find missing number in array of 0 to n.
     * LeetCode #268 (Missing Number)
     *
     * Input: [4, 0, 3, 1]
     * Output: 2 (numbers 0,1,3,4 present, 2 is missing)
     *
     * APPROACH:
     * - Array has n numbers from range [0, n]
     * - After cyclic sort, missing number's index will have wrong value
     */
    public static int findMissingNumber(int[] nums) {
        int i = 0;

        // Cyclic sort for range [0, n]
        while (i < nums.length) {
            // Number should be at index = number itself
            int correctIndex = nums[i];

            // Ignore n (out of bounds) and swap others
            if (nums[i] < nums.length && nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }

        // Find first index with wrong value
        for (i = 0; i < nums.length; i++) {
            if (nums[i] != i) {
                return i; // This index is the missing number
            }
        }

        // If all present, missing number is n
        return nums.length;
    }

    // ==================== EXAMPLE 3: Find All Missing Numbers ====================
    /**
     * Problem: Find all missing numbers in array of 1 to n.
     * LeetCode #448 (Find All Numbers Disappeared in an Array)
     *
     * Input: [2, 3, 1, 8, 2, 3, 5, 1]
     * Output: [4, 6, 7] (these numbers are missing)
     *
     * APPROACH:
     * - After cyclic sort, indices with wrong values are missing numbers
     */
    public static List<Integer> findAllMissingNumbers(int[] nums) {
        int i = 0;

        // Cyclic sort for range [1, n]
        while (i < nums.length) {
            int correctIndex = nums[i] - 1;

            if (nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }

        // Collect all missing numbers
        List<Integer> missingNumbers = new ArrayList<>();
        for (i = 0; i < nums.length; i++) {
            if (nums[i] != i + 1) {
                missingNumbers.add(i + 1); // This number should be here
            }
        }

        return missingNumbers;
    }

    // ==================== EXAMPLE 4: Find Duplicate Number ====================
    /**
     * Problem: Find duplicate number in array of 1 to n.
     * LeetCode #287 (Find the Duplicate Number)
     *
     * Input: [1, 4, 4, 3, 2]
     * Output: 4 (appears twice)
     *
     * APPROACH:
     * - While sorting, if we find number already at correct position, it's duplicate
     */
    public static int findDuplicate(int[] nums) {
        int i = 0;

        while (i < nums.length) {
            // Number should be at index = number - 1
            int correctIndex = nums[i] - 1;

            if (nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }

        // After sorting, duplicate will be at wrong position
        for (i = 0; i < nums.length; i++) {
            if (nums[i] != i + 1) {
                return nums[i]; // This is the duplicate
            }
        }

        return -1; // Should never reach here
    }

    // ==================== EXAMPLE 5: Find All Duplicates ====================
    /**
     * Problem: Find all duplicates in array of 1 to n.
     * LeetCode #442 (Find All Duplicates in an Array)
     *
     * Input: [3, 4, 4, 5, 5]
     * Output: [4, 5]
     *
     * APPROACH:
     * - After cyclic sort, duplicates will be at positions where they don't belong
     */
    public static List<Integer> findAllDuplicates(int[] nums) {
        int i = 0;

        // Cyclic sort
        while (i < nums.length) {
            int correctIndex = nums[i] - 1;

            if (nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }

        // Collect duplicates
        List<Integer> duplicates = new ArrayList<>();
        for (i = 0; i < nums.length; i++) {
            if (nums[i] != i + 1) {
                duplicates.add(nums[i]);
            }
        }

        return duplicates;
    }

    // ==================== EXAMPLE 6: Find Corrupt Pair ====================
    /**
     * Problem: Find the number that appears twice and the number that's missing.
     * LeetCode #645 (Set Mismatch)
     *
     * Input: [3, 1, 2, 5, 2]
     * Output: [2, 4] (2 is duplicate, 4 is missing)
     *
     * APPROACH:
     * - After cyclic sort, one position will have duplicate
     * - That position's index+1 is the missing number
     */
    public static int[] findCorruptPair(int[] nums) {
        int i = 0;

        // Cyclic sort
        while (i < nums.length) {
            int correctIndex = nums[i] - 1;

            if (nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }

        // Find the corrupt pair
        for (i = 0; i < nums.length; i++) {
            if (nums[i] != i + 1) {
                // nums[i] is duplicate, i+1 is missing
                return new int[] {nums[i], i + 1};
            }
        }

        return new int[] {-1, -1};
    }

    // ==================== EXAMPLE 7: Find First K Missing Positive ====================
    /**
     * Problem: Find first k missing positive numbers.
     *
     * Input: [3, -1, 4, 5, 5], k = 3
     * Output: [1, 2, 6] (first 3 missing positive numbers)
     *
     * APPROACH:
     * - Ignore negative numbers and numbers > n
     * - Use cyclic sort for positive numbers in range
     * - Find missing numbers from sorted array
     * - Add extra numbers if needed (n+1, n+2, ...)
     */
    public static List<Integer> findFirstKMissingPositive(int[] nums, int k) {
        int i = 0;
        int n = nums.length;

        // Cyclic sort (ignore negatives and > n)
        while (i < n) {
            int correctIndex = nums[i] - 1;

            // Only swap if number is in valid range and not at correct position
            if (nums[i] > 0 && nums[i] <= n && nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }

        // Collect missing numbers
        List<Integer> missingNumbers = new ArrayList<>();
        Set<Integer> extraNumbers = new HashSet<>();

        // Find missing numbers from array
        for (i = 0; i < n && missingNumbers.size() < k; i++) {
            if (nums[i] != i + 1) {
                missingNumbers.add(i + 1);
                extraNumbers.add(nums[i]); // Track what's actually there
            }
        }

        // If still need more numbers, add n+1, n+2, ...
        i = 1;
        while (missingNumbers.size() < k) {
            int candidate = n + i;
            // Make sure it's not in extra numbers
            if (!extraNumbers.contains(candidate)) {
                missingNumbers.add(candidate);
            }
            i++;
        }

        return missingNumbers;
    }

    // ==================== EXAMPLE 8: First Missing Positive ====================
    /**
     * Problem: Find smallest missing positive number.
     * LeetCode #41 (First Missing Positive)
     *
     * Input: [3, 4, -1, 1]
     * Output: 2 (smallest missing positive)
     *
     * APPROACH:
     * - Use cyclic sort, ignore negatives and numbers > n
     * - First index with wrong value+1 is the answer
     */
    public static int findFirstMissingPositive(int[] nums) {
        int i = 0;
        int n = nums.length;

        // Cyclic sort
        while (i < n) {
            int correctIndex = nums[i] - 1;

            // Only process positive numbers in range [1, n]
            if (nums[i] > 0 && nums[i] <= n && nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }

        // Find first missing positive
        for (i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        // All 1 to n present, return n+1
        return n + 1;
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 5: CYCLIC SORT ===\n");

        // Test 1: Cyclic Sort
        System.out.println("1. Cyclic Sort:");
        int[] arr1 = {3, 1, 5, 4, 2};
        System.out.println("   Input: " + Arrays.toString(arr1));
        cyclicSort(arr1);
        System.out.println("   Output: " + Arrays.toString(arr1) + "\n");

        // Test 2: Find Missing Number
        System.out.println("2. Find Missing Number:");
        System.out.println("   Input: [4, 0, 3, 1]");
        System.out.println("   Output: " + findMissingNumber(new int[]{4, 0, 3, 1}) + "\n");

        // Test 3: Find All Missing Numbers
        System.out.println("3. Find All Missing Numbers:");
        System.out.println("   Input: [2, 3, 1, 8, 2, 3, 5, 1]");
        System.out.println("   Output: " + findAllMissingNumbers(new int[]{2, 3, 1, 8, 2, 3, 5, 1}) + "\n");

        // Test 4: Find Duplicate
        System.out.println("4. Find Duplicate Number:");
        System.out.println("   Input: [1, 4, 4, 3, 2]");
        System.out.println("   Output: " + findDuplicate(new int[]{1, 4, 4, 3, 2}) + "\n");

        // Test 5: Find All Duplicates
        System.out.println("5. Find All Duplicates:");
        System.out.println("   Input: [3, 4, 4, 5, 5]");
        System.out.println("   Output: " + findAllDuplicates(new int[]{3, 4, 4, 5, 5}) + "\n");

        // Test 6: Find Corrupt Pair
        System.out.println("6. Find Corrupt Pair:");
        System.out.println("   Input: [3, 1, 2, 5, 2]");
        System.out.println("   Output: " + Arrays.toString(findCorruptPair(new int[]{3, 1, 2, 5, 2})));
        System.out.println("   Explanation: [duplicate, missing]\n");

        // Test 7: First K Missing Positive
        System.out.println("7. First K Missing Positive:");
        System.out.println("   Input: [3, -1, 4, 5, 5], k=3");
        System.out.println("   Output: " + findFirstKMissingPositive(new int[]{3, -1, 4, 5, 5}, 3) + "\n");

        // Test 8: First Missing Positive
        System.out.println("8. First Missing Positive:");
        System.out.println("   Input: [3, 4, -1, 1]");
        System.out.println("   Output: " + findFirstMissingPositive(new int[]{3, 4, -1, 1}));
    }
}
