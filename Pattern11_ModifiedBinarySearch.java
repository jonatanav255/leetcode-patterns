import java.util.*;

/**
 * PATTERN 11: MODIFIED BINARY SEARCH
 *
 * WHEN TO USE:
 * - Sorted array or search space
 * - Need O(log n) time complexity
 * - Find specific element or boundary
 * - Keywords: "sorted", "search", "find", "rotated"
 *
 * HOW IT WORKS:
 * - Divide search space in half each iteration
 * - Determine which half contains target
 * - Repeat until found or space exhausted
 *
 * TEMPLATE:
 * left = 0, right = length - 1
 * while (left <= right) {
 *     mid = left + (right - left) / 2
 *     if (arr[mid] == target) return mid
 *     if (condition) right = mid - 1
 *     else left = mid + 1
 * }
 *
 * VARIATIONS:
 * - Find exact match
 * - Find first/last occurrence
 * - Find ceiling/floor
 * - Search in rotated array
 * - Search in 2D matrix
 *
 * TIME COMPLEXITY: O(log n)
 * SPACE COMPLEXITY: O(1)
 */
public class Pattern11_ModifiedBinarySearch {

    // ==================== EXAMPLE 1: Order-Agnostic Binary Search ====================
    /**
     * Problem: Binary search in array (ascending or descending).
     *
     * Input: arr = [10, 8, 6, 4, 2], target = 6
     * Output: 2 (index of 6)
     */
    public static int orderAgnosticSearch(int[] arr, int target) {
        if (arr.length == 0) return -1;

        // Determine if ascending or descending
        boolean isAscending = arr[0] < arr[arr.length - 1];

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (isAscending) {
                // Ascending order
                if (arr[mid] < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            } else {
                // Descending order
                if (arr[mid] > target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1; // Not found
    }

    // ==================== EXAMPLE 2: Ceiling and Floor ====================
    /**
     * Problem: Find smallest element >= target (ceiling).
     *
     * Input: arr = [1, 3, 8, 10, 15], target = 12
     * Output: 15 (smallest element >= 12)
     */
    public static int findCeiling(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        // If target larger than largest element
        if (target > arr[right]) return -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            }

            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // left is the ceiling index
        return arr[left];
    }

    /**
     * Find largest element <= target (floor)
     */
    public static int findFloor(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        // If target smaller than smallest element
        if (target < arr[left]) return -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            }

            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // right is the floor index
        return arr[right];
    }

    // ==================== EXAMPLE 3: First and Last Position ====================
    /**
     * Problem: Find first and last position of target in sorted array.
     * LeetCode #34 (Find First and Last Position of Element in Sorted Array)
     *
     * Input: arr = [5, 7, 7, 8, 8, 10], target = 8
     * Output: [3, 4]
     */
    public static int[] searchRange(int[] arr, int target) {
        int[] result = {-1, -1};

        // Find first occurrence
        result[0] = findBoundary(arr, target, true);

        // Find last occurrence
        result[1] = findBoundary(arr, target, false);

        return result;
    }

    /**
     * Helper: Find first or last occurrence
     */
    private static int findBoundary(int[] arr, int target, boolean findFirst) {
        int left = 0;
        int right = arr.length - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                result = mid; // Found target

                if (findFirst) {
                    right = mid - 1; // Continue searching left for first
                } else {
                    left = mid + 1; // Continue searching right for last
                }
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    // ==================== EXAMPLE 4: Search in Rotated Array ====================
    /**
     * Problem: Search in rotated sorted array.
     * LeetCode #33 (Search in Rotated Sorted Array)
     *
     * Input: arr = [4, 5, 6, 7, 0, 1, 2], target = 0
     * Output: 4
     *
     * APPROACH:
     * - One half of array is always sorted
     * - Determine which half is sorted
     * - Check if target is in sorted half
     */
    public static int searchRotated(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            // Check which half is sorted
            if (arr[left] <= arr[mid]) {
                // Left half is sorted
                if (target >= arr[left] && target < arr[mid]) {
                    right = mid - 1; // Target in left half
                } else {
                    left = mid + 1; // Target in right half
                }
            } else {
                // Right half is sorted
                if (target > arr[mid] && target <= arr[right]) {
                    left = mid + 1; // Target in right half
                } else {
                    right = mid - 1; // Target in left half
                }
            }
        }

        return -1; // Not found
    }

    // ==================== EXAMPLE 5: Find Minimum in Rotated Array ====================
    /**
     * Problem: Find minimum element in rotated sorted array.
     * LeetCode #153 (Find Minimum in Rotated Sorted Array)
     *
     * Input: [4, 5, 6, 7, 0, 1, 2]
     * Output: 0
     */
    public static int findMin(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            // If mid element > right element, min is in right half
            if (arr[mid] > arr[right]) {
                left = mid + 1;
            } else {
                // Min is in left half (including mid)
                right = mid;
            }
        }

        return arr[left];
    }

    // ==================== EXAMPLE 6: Search in Infinite Sorted Array ====================
    /**
     * Problem: Find target in infinite sorted array.
     *
     * APPROACH:
     * 1. Find bounds: start with size 1, double until arr[end] > target
     * 2. Binary search in bounds
     */
    public static int searchInfiniteArray(int[] arr, int target) {
        // Find bounds
        int start = 0;
        int end = 1;

        // Double the bounds until we pass the target
        while (arr[end] < target) {
            start = end + 1;
            end = end * 2;

            // In real infinite array, we'd check for ArrayIndexOutOfBounds
            if (end >= arr.length) {
                end = arr.length - 1;
                break;
            }
        }

        // Binary search in [start, end]
        return binarySearch(arr, target, start, end);
    }

    private static int binarySearch(int[] arr, int target, int left, int right) {
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    // ==================== EXAMPLE 7: Search in 2D Matrix ====================
    /**
     * Problem: Search in row and column sorted matrix.
     * LeetCode #74 (Search a 2D Matrix)
     *
     * Matrix properties:
     * - Each row sorted left to right
     * - First element of row > last element of previous row
     *
     * APPROACH: Treat as 1D sorted array
     */
    public static boolean searchMatrix(int[][] matrix, int target) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }

        int rows = matrix.length;
        int cols = matrix[0].length;

        int left = 0;
        int right = rows * cols - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Convert 1D index to 2D
            int row = mid / cols;
            int col = mid % cols;
            int midValue = matrix[row][col];

            if (midValue == target) {
                return true;
            }

            if (midValue < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return false;
    }

    // ==================== EXAMPLE 8: Peak Element ====================
    /**
     * Problem: Find a peak element (element greater than neighbors).
     * LeetCode #162 (Find Peak Element)
     *
     * Input: [1, 2, 3, 1]
     * Output: 2 (index of peak element 3)
     */
    public static int findPeakElement(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            // If mid is smaller than next, peak is on right
            if (arr[mid] < arr[mid + 1]) {
                left = mid + 1;
            } else {
                // Peak is on left (or mid is peak)
                right = mid;
            }
        }

        return left; // left == right, peak element
    }

    // ==================== EXAMPLE 9: Square Root ====================
    /**
     * Problem: Find integer square root (floor of sqrt).
     * LeetCode #69 (Sqrt(x))
     *
     * Input: 8
     * Output: 2 (sqrt(8) ≈ 2.828, floor = 2)
     */
    public static int mySqrt(int x) {
        if (x < 2) return x;

        int left = 2;
        int right = x / 2; // sqrt(x) can't be > x/2 for x >= 2

        while (left <= right) {
            int mid = left + (right - left) / 2;
            long square = (long) mid * mid; // Use long to avoid overflow

            if (square == x) {
                return mid;
            }

            if (square < x) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return right; // Floor of sqrt
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 11: MODIFIED BINARY SEARCH ===\n");

        // Test 1: Order-Agnostic Search
        System.out.println("1. Order-Agnostic Binary Search:");
        System.out.println("   Input: [10, 8, 6, 4, 2], target=6");
        System.out.println("   Output: " + orderAgnosticSearch(new int[]{10, 8, 6, 4, 2}, 6) + "\n");

        // Test 2: Ceiling and Floor
        System.out.println("2. Ceiling and Floor:");
        int[] arr2 = {1, 3, 8, 10, 15};
        System.out.println("   Input: [1, 3, 8, 10, 15], target=12");
        System.out.println("   Ceiling: " + findCeiling(arr2, 12));
        System.out.println("   Floor: " + findFloor(arr2, 12) + "\n");

        // Test 3: First and Last Position
        System.out.println("3. Find First and Last Position:");
        System.out.println("   Input: [5, 7, 7, 8, 8, 10], target=8");
        System.out.println("   Output: " + Arrays.toString(searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8)) + "\n");

        // Test 4: Search in Rotated Array
        System.out.println("4. Search in Rotated Array:");
        System.out.println("   Input: [4, 5, 6, 7, 0, 1, 2], target=0");
        System.out.println("   Output: " + searchRotated(new int[]{4, 5, 6, 7, 0, 1, 2}, 0) + "\n");

        // Test 5: Find Minimum in Rotated Array
        System.out.println("5. Find Minimum in Rotated Array:");
        System.out.println("   Input: [4, 5, 6, 7, 0, 1, 2]");
        System.out.println("   Output: " + findMin(new int[]{4, 5, 6, 7, 0, 1, 2}) + "\n");

        // Test 6: Search in Infinite Array
        System.out.println("6. Search in Infinite Array:");
        System.out.println("   Input: [1, 3, 5, 7, 9, 11, 13, 15, 17, 19], target=13");
        System.out.println("   Output: " + searchInfiniteArray(new int[]{1, 3, 5, 7, 9, 11, 13, 15, 17, 19}, 13) + "\n");

        // Test 7: Search in 2D Matrix
        System.out.println("7. Search in 2D Matrix:");
        int[][] matrix = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        System.out.println("   Target: 3");
        System.out.println("   Found: " + searchMatrix(matrix, 3) + "\n");

        // Test 8: Find Peak Element
        System.out.println("8. Find Peak Element:");
        System.out.println("   Input: [1, 2, 3, 1]");
        System.out.println("   Output: " + findPeakElement(new int[]{1, 2, 3, 1}) + "\n");

        // Test 9: Square Root
        System.out.println("9. Integer Square Root:");
        System.out.println("   Input: 8");
        System.out.println("   Output: " + mySqrt(8));
    }
}
