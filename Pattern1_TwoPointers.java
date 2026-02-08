import java.util.*;

/**
 * PATTERN 1: TWO POINTERS
 *
 * WHEN TO USE:
 * - Dealing with sorted arrays/linked lists
 * - Need to find pairs or triplets with specific sum
 * - Need to compare elements from different ends
 * - Want to achieve O(n) time with O(1) space
 *
 * HOW IT WORKS:
 * - Use two pointers starting at different positions
 * - Move pointers based on conditions
 * - Common variations:
 *   1. Opposite ends (left & right)
 *   2. Same direction (slow & fast)
 *   3. Different arrays (pointer in each)
 *
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Pattern1_TwoPointers {

    // ==================== EXAMPLE 1: Pair with Target Sum ====================
    /**
     * Problem: Given a sorted array, find two numbers that add up to a target.
     * LeetCode #1 (Two Sum variant for sorted array)
     *
     * Input: arr = [1, 2, 3, 4, 6], target = 6
     * Output: [1, 3] (indices where arr[1] + arr[3] = 2 + 4 = 6)
     */
    public static int[] pairWithTargetSum(int[] arr, int target) {
        // Initialize two pointers
        int left = 0;                    // Start from beginning
        int right = arr.length - 1;      // Start from end

        // Move pointers until they meet
        while (left < right) {
            int currentSum = arr[left] + arr[right];

            // If we found the target, return indices
            if (currentSum == target) {
                return new int[] {left, right};
            }

            // If sum is too small, move left pointer right to increase sum
            if (currentSum < target) {
                left++;
            }
            // If sum is too large, move right pointer left to decrease sum
            else {
                right--;
            }
        }

        // No pair found
        return new int[] {-1, -1};
    }

    // ==================== EXAMPLE 2: Remove Duplicates ====================
    /**
     * Problem: Remove duplicates from sorted array in-place.
     * LeetCode #26 (Remove Duplicates from Sorted Array)
     *
     * Input: arr = [2, 3, 3, 3, 6, 9, 9]
     * Output: 4 (array becomes [2, 3, 6, 9, _, _, _])
     */
    public static int removeDuplicates(int[] arr) {
        // Edge case: empty or single element
        if (arr.length <= 1) return arr.length;

        // nextNonDuplicate: position to place next unique element
        int nextNonDuplicate = 1;

        // i: explores the array looking for unique elements
        for (int i = 1; i < arr.length; i++) {
            // If current element is different from previous
            if (arr[i] != arr[nextNonDuplicate - 1]) {
                // Place it at nextNonDuplicate position
                arr[nextNonDuplicate] = arr[i];
                nextNonDuplicate++;
            }
            // If duplicate, just skip it (i moves forward)
        }

        // Return length of array without duplicates
        return nextNonDuplicate;
    }

    // ==================== EXAMPLE 3: Squaring Sorted Array ====================
    /**
     * Problem: Square elements of sorted array and return in sorted order.
     * LeetCode #977 (Squares of a Sorted Array)
     *
     * Input: arr = [-2, -1, 0, 2, 3]
     * Output: [0, 1, 4, 4, 9]
     *
     * KEY INSIGHT: Largest square will be at either end (largest negative or largest positive)
     */
    public static int[] makeSquares(int[] arr) {
        int n = arr.length;
        int[] squares = new int[n];

        // Pointers at both ends
        int left = 0;
        int right = n - 1;

        // Fill result array from end to beginning (largest to smallest)
        int highestSquareIdx = n - 1;

        while (left <= right) {
            int leftSquare = arr[left] * arr[left];
            int rightSquare = arr[right] * arr[right];

            // Compare squares and place larger one at end
            if (leftSquare > rightSquare) {
                squares[highestSquareIdx] = leftSquare;
                left++;  // Move left pointer inward
            } else {
                squares[highestSquareIdx] = rightSquare;
                right--; // Move right pointer inward
            }
            highestSquareIdx--; // Move to next position (towards beginning)
        }

        return squares;
    }

    // ==================== EXAMPLE 4: Triplet Sum to Zero ====================
    /**
     * Problem: Find all unique triplets that sum to zero.
     * LeetCode #15 (3Sum)
     *
     * Input: arr = [-3, 0, 1, 2, -1, 1, -2]
     * Output: [[-3, 1, 2], [-2, 0, 2], [-2, 1, 1], [-1, 0, 1]]
     */
    public static List<List<Integer>> searchTriplets(int[] arr) {
        // Sort array first (required for two pointers)
        Arrays.sort(arr); // [-3, -2, -1, 0, 1, 1, 2]
        List<List<Integer>> triplets = new ArrayList<>();

        // Fix one number, find pair for remaining two using two pointers
        for (int i = 0; i < arr.length - 2; i++) {
            // Skip duplicates for first number
            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }

            // Now find pair that sums to -arr[i]
            searchPair(arr, -arr[i], i + 1, triplets);
        }

        return triplets;
    }

    /**
     * Helper: Find pair in arr[left...end] that sums to targetSum
     */
    private static void searchPair(int[] arr, int targetSum, int left, List<List<Integer>> triplets) {
        int right = arr.length - 1;

        while (left < right) {
            int currentSum = arr[left] + arr[right];

            if (currentSum == targetSum) {
                // Found a triplet
                triplets.add(Arrays.asList(-targetSum, arr[left], arr[right]));
                left++;
                right--;

                // Skip duplicates for second number
                while (left < right && arr[left] == arr[left - 1]) {
                    left++;
                }
                // Skip duplicates for third number
                while (left < right && arr[right] == arr[right + 1]) {
                    right--;
                }
            } else if (currentSum < targetSum) {
                left++; // Need larger sum
            } else {
                right--; // Need smaller sum
            }
        }
    }

    // ==================== EXAMPLE 5: Triplet Sum Close to Target ====================
    /**
     * Problem: Find triplet with sum closest to target.
     * LeetCode #16 (3Sum Closest)
     *
     * Input: arr = [-2, 0, 1, 2], target = 2
     * Output: 1 (triplet [-2, 1, 2] has sum 1, closest to 2)
     */
    public static int tripletSumCloseToTarget(int[] arr, int targetSum) {
        Arrays.sort(arr);
        int smallestDifference = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length - 2; i++) {
            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {
                // Calculate difference from target
                int currentDifference = targetSum - arr[i] - arr[left] - arr[right];

                // If exact match found
                if (currentDifference == 0) {
                    return targetSum; // Sum equals target
                }

                // Update smallest difference if current is closer
                if (Math.abs(currentDifference) < Math.abs(smallestDifference)) {
                    smallestDifference = currentDifference;
                }

                // Move pointers based on difference
                if (currentDifference > 0) {
                    left++; // Need larger sum
                } else {
                    right--; // Need smaller sum
                }
            }
        }

        // Return the sum closest to target
        return targetSum - smallestDifference;
    }

    // ==================== EXAMPLE 6: Dutch National Flag ====================
    /**
     * Problem: Sort array of 0s, 1s, and 2s in-place.
     * LeetCode #75 (Sort Colors)
     *
     * Input: arr = [1, 0, 2, 1, 0]
     * Output: [0, 0, 1, 1, 2]
     *
     * APPROACH: Use three pointers
     * - low: boundary for 0s (everything before low is 0)
     * - high: boundary for 2s (everything after high is 2)
     * - i: current element being examined
     */
    public static void dutchFlagSort(int[] arr) {
        int low = 0;              // Pointer for 0s
        int high = arr.length - 1; // Pointer for 2s
        int i = 0;                // Current element

        while (i <= high) {
            if (arr[i] == 0) {
                // Swap with low and move both pointers right
                swap(arr, i, low);
                i++;
                low++;
            } else if (arr[i] == 1) {
                // 1 is in correct middle section, just move forward
                i++;
            } else { // arr[i] == 2
                // Swap with high and move high pointer left
                swap(arr, i, high);
                high--;
                // Don't increment i because we need to examine swapped element
            }
        }
    }

    /**
     * Helper: Swap two elements in array
     */
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 1: TWO POINTERS ===\n");

        // Test 1: Pair with Target Sum
        System.out.println("1. Pair with Target Sum:");
        int[] result1 = pairWithTargetSum(new int[]{1, 2, 3, 4, 6}, 6);
        System.out.println("   Input: [1, 2, 3, 4, 6], target=6");
        System.out.println("   Output: [" + result1[0] + ", " + result1[1] + "]");
        System.out.println("   Explanation: arr[1]=2 + arr[3]=4 = 6\n");

        // Test 2: Remove Duplicates
        System.out.println("2. Remove Duplicates:");
        int[] arr2 = {2, 3, 3, 3, 6, 9, 9};
        System.out.println("   Input: [2, 3, 3, 3, 6, 9, 9]");
        int length = removeDuplicates(arr2);
        System.out.print("   Output: Length=" + length + ", Array=[");
        for (int i = 0; i < length; i++) {
            System.out.print(arr2[i] + (i < length - 1 ? ", " : ""));
        }
        System.out.println("]\n");

        // Test 3: Squaring Sorted Array
        System.out.println("3. Squaring Sorted Array:");
        int[] result3 = makeSquares(new int[]{-2, -1, 0, 2, 3});
        System.out.println("   Input: [-2, -1, 0, 2, 3]");
        System.out.println("   Output: " + Arrays.toString(result3) + "\n");

        // Test 4: Triplet Sum to Zero
        System.out.println("4. Triplet Sum to Zero:");
        List<List<Integer>> result4 = searchTriplets(new int[]{-3, 0, 1, 2, -1, 1, -2});
        System.out.println("   Input: [-3, 0, 1, 2, -1, 1, -2]");
        System.out.println("   Output: " + result4 + "\n");

        // Test 5: Triplet Sum Close to Target
        System.out.println("5. Triplet Sum Close to Target:");
        int result5 = tripletSumCloseToTarget(new int[]{-2, 0, 1, 2}, 2);
        System.out.println("   Input: [-2, 0, 1, 2], target=2");
        System.out.println("   Output: " + result5 + "\n");

        // Test 6: Dutch National Flag
        System.out.println("6. Dutch National Flag (Sort Colors):");
        int[] arr6 = {1, 0, 2, 1, 0};
        System.out.println("   Input: [1, 0, 2, 1, 0]");
        dutchFlagSort(arr6);
        System.out.println("   Output: " + Arrays.toString(arr6));
    }
}
