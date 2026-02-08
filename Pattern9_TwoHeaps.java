import java.util.*;

/**
 * PATTERN 9: TWO HEAPS
 *
 * WHEN TO USE:
 * - Need to find median of stream of numbers
 * - Maintain two halves of data (smaller and larger)
 * - Keywords: "median", "middle element", "data stream"
 *
 * HOW IT WORKS:
 * - Use two heaps to divide numbers:
 *   1. Max Heap: stores smaller half (largest element on top)
 *   2. Min Heap: stores larger half (smallest element on top)
 *
 * - Median is either:
 *   - Top of max heap (if odd count)
 *   - Average of both heap tops (if even count)
 *
 * INVARIANTS TO MAINTAIN:
 * - Max heap size = min heap size OR max heap size = min heap size + 1
 * - All elements in max heap <= all elements in min heap
 *
 * TIME COMPLEXITY:
 * - Insert: O(log n) - heap insertion
 * - Find median: O(1) - just peek at heap tops
 * SPACE COMPLEXITY: O(n) - storing all elements
 */
public class Pattern9_TwoHeaps {

    // ==================== EXAMPLE 1: Find Median from Data Stream ====================
    /**
     * Problem: Design a data structure that supports adding numbers and finding median.
     * LeetCode #295 (Find Median from Data Stream)
     *
     * Example:
     * addNum(1)   -> median = 1
     * addNum(2)   -> median = 1.5
     * addNum(3)   -> median = 2
     */
    static class MedianFinder {
        // Max heap for smaller half (stores negatives for max behavior)
        PriorityQueue<Integer> maxHeap;
        // Min heap for larger half
        PriorityQueue<Integer> minHeap;

        public MedianFinder() {
            maxHeap = new PriorityQueue<>((a, b) -> b - a); // Max heap
            minHeap = new PriorityQueue<>(); // Min heap (default)
        }

        /**
         * Add number to data structure
         */
        public void addNum(int num) {
            // Step 1: Add to appropriate heap
            if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
                maxHeap.offer(num); // Add to smaller half
            } else {
                minHeap.offer(num); // Add to larger half
            }

            // Step 2: Rebalance heaps
            // Max heap should have at most 1 more element than min heap
            if (maxHeap.size() > minHeap.size() + 1) {
                minHeap.offer(maxHeap.poll());
            } else if (minHeap.size() > maxHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }
        }

        /**
         * Find median in O(1) time
         */
        public double findMedian() {
            if (maxHeap.size() == minHeap.size()) {
                // Even count: average of two middle elements
                return (maxHeap.peek() + minHeap.peek()) / 2.0;
            }
            // Odd count: max heap has the middle element
            return maxHeap.peek();
        }
    }

    // ==================== EXAMPLE 2: Sliding Window Median ====================
    /**
     * Problem: Find median of all k-sized windows in array.
     * LeetCode #480 (Sliding Window Median)
     *
     * Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
     * Output: [1, -1, -1, 3, 5, 6]
     *
     * APPROACH:
     * - Use two heaps with ability to remove elements
     * - Slide window by adding new element and removing old element
     */
    public static double[] medianSlidingWindow(int[] nums, int k) {
        double[] result = new double[nums.length - k + 1];

        // Max heap for smaller half, min heap for larger half
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b.compareTo(a));
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int i = 0; i < nums.length; i++) {
            // Add new element
            if (maxHeap.isEmpty() || nums[i] <= maxHeap.peek()) {
                maxHeap.offer(nums[i]);
            } else {
                minHeap.offer(nums[i]);
            }

            // Rebalance
            rebalance(maxHeap, minHeap);

            // If window is complete
            if (i >= k - 1) {
                // Calculate median
                if (maxHeap.size() == minHeap.size()) {
                    result[i - k + 1] = ((double) maxHeap.peek() + minHeap.peek()) / 2.0;
                } else {
                    result[i - k + 1] = maxHeap.peek();
                }

                // Remove element going out of window
                int elementToRemove = nums[i - k + 1];
                if (elementToRemove <= maxHeap.peek()) {
                    maxHeap.remove(elementToRemove);
                } else {
                    minHeap.remove(elementToRemove);
                }

                // Rebalance after removal
                rebalance(maxHeap, minHeap);
            }
        }

        return result;
    }

    /**
     * Helper: Rebalance heaps
     */
    private static void rebalance(PriorityQueue<Integer> maxHeap, PriorityQueue<Integer> minHeap) {
        if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.offer(maxHeap.poll());
        } else if (minHeap.size() > maxHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    // ==================== EXAMPLE 3: IPO (Maximize Capital) ====================
    /**
     * Problem: Maximize capital by selecting at most k projects.
     * LeetCode #502 (IPO)
     *
     * Given:
     * - capitals[i]: capital needed for project i
     * - profits[i]: profit from project i
     * - w: initial capital
     * - k: max number of projects
     *
     * Find: Maximum capital after at most k projects
     *
     * APPROACH:
     * - Min heap: all projects by capital requirement
     * - Max heap: available projects (we can afford) by profit
     * - Greedily select highest profit project we can afford
     */
    public static int findMaximizedCapital(int[] capitals, int[] profits, int k, int w) {
        int n = capitals.length;

        // Min heap of projects by capital requirement
        PriorityQueue<Integer> minCapitalHeap = new PriorityQueue<>(
            (i1, i2) -> capitals[i1] - capitals[i2]
        );

        // Add all project indices
        for (int i = 0; i < n; i++) {
            minCapitalHeap.offer(i);
        }

        // Max heap of available projects by profit
        PriorityQueue<Integer> maxProfitHeap = new PriorityQueue<>(
            (i1, i2) -> profits[i2] - profits[i1]
        );

        // Select up to k projects
        for (int i = 0; i < k; i++) {
            // Move all affordable projects to max heap
            while (!minCapitalHeap.isEmpty() &&
                   capitals[minCapitalHeap.peek()] <= w) {
                maxProfitHeap.offer(minCapitalHeap.poll());
            }

            // If no projects available, break
            if (maxProfitHeap.isEmpty()) {
                break;
            }

            // Select project with max profit
            w += profits[maxProfitHeap.poll()];
        }

        return w;
    }

    // ==================== EXAMPLE 4: Next Interval ====================
    /**
     * Problem: For each interval, find the next interval that starts after current ends.
     * LeetCode #436 (Find Right Interval)
     *
     * Input: [[1,4], [2,3], [3,4]]
     * Output: [2, 2, -1]
     * Explanation:
     * - Interval 0 [1,4]: next starts at 3, which is interval 2
     * - Interval 1 [2,3]: next starts at 3, which is interval 2
     * - Interval 2 [3,4]: no next interval
     *
     * APPROACH:
     * - Max heap: intervals by end time
     * - Max heap: intervals by start time
     * - For each interval ending, find next one starting
     */
    static class Interval {
        int start;
        int end;
        int index;

        Interval(int start, int end, int index) {
            this.start = start;
            this.end = end;
            this.index = index;
        }
    }

    public static int[] findRightInterval(int[][] intervals) {
        int n = intervals.length;
        int[] result = new int[n];

        // Max heap by start time
        PriorityQueue<Interval> maxStartHeap = new PriorityQueue<>(
            (a, b) -> b.start - a.start
        );

        // Max heap by end time
        PriorityQueue<Interval> maxEndHeap = new PriorityQueue<>(
            (a, b) -> b.end - a.end
        );

        // Add all intervals
        for (int i = 0; i < n; i++) {
            Interval interval = new Interval(intervals[i][0], intervals[i][1], i);
            maxStartHeap.offer(interval);
            maxEndHeap.offer(interval);
        }

        // Process intervals by end time
        while (!maxEndHeap.isEmpty()) {
            Interval topEnd = maxEndHeap.poll();

            result[topEnd.index] = -1; // Default: no next interval

            // Find interval with smallest start >= topEnd.end
            if (!maxStartHeap.isEmpty() && maxStartHeap.peek().start >= topEnd.end) {
                Interval topStart = maxStartHeap.poll();

                // Find the closest (smallest) start time
                while (!maxStartHeap.isEmpty() && maxStartHeap.peek().start >= topEnd.end) {
                    topStart = maxStartHeap.poll();
                }

                result[topEnd.index] = topStart.index;

                // Put back for future comparisons
                maxStartHeap.offer(topStart);
            }
        }

        return result;
    }

    // ==================== EXAMPLE 5: Median of Two Sorted Arrays ====================
    /**
     * Problem: Find median of two sorted arrays.
     * LeetCode #4 (Median of Two Sorted Arrays)
     *
     * APPROACH: Use binary search, but can also solve with two heaps conceptually
     * Here we show the two-heaps approach (not optimal for this specific problem)
     */
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        MedianFinder finder = new MedianFinder();

        // Add all elements from both arrays
        for (int num : nums1) {
            finder.addNum(num);
        }
        for (int num : nums2) {
            finder.addNum(num);
        }

        return finder.findMedian();
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 9: TWO HEAPS ===\n");

        // Test 1: Median Finder
        System.out.println("1. Find Median from Data Stream:");
        MedianFinder mf = new MedianFinder();
        mf.addNum(1);
        System.out.println("   Add 1, Median: " + mf.findMedian());
        mf.addNum(2);
        System.out.println("   Add 2, Median: " + mf.findMedian());
        mf.addNum(3);
        System.out.println("   Add 3, Median: " + mf.findMedian());
        mf.addNum(4);
        System.out.println("   Add 4, Median: " + mf.findMedian() + "\n");

        // Test 2: Sliding Window Median
        System.out.println("2. Sliding Window Median (k=3):");
        int[] nums2 = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println("   Input: " + Arrays.toString(nums2));
        System.out.println("   Output: " + Arrays.toString(medianSlidingWindow(nums2, 3)) + "\n");

        // Test 3: IPO (Maximize Capital)
        System.out.println("3. IPO - Maximize Capital:");
        int[] capitals = {0, 1, 2};
        int[] profits = {1, 2, 3};
        int k = 2, w = 0;
        System.out.println("   Capitals: " + Arrays.toString(capitals));
        System.out.println("   Profits: " + Arrays.toString(profits));
        System.out.println("   Initial capital: " + w + ", Max projects: " + k);
        System.out.println("   Max capital: " + findMaximizedCapital(capitals, profits, k, w) + "\n");

        // Test 4: Find Right Interval
        System.out.println("4. Find Right Interval:");
        int[][] intervals = {{1, 4}, {2, 3}, {3, 4}};
        System.out.println("   Input: [[1,4], [2,3], [3,4]]");
        System.out.println("   Output: " + Arrays.toString(findRightInterval(intervals)) + "\n");

        // Test 5: Median of Two Sorted Arrays
        System.out.println("5. Median of Two Sorted Arrays:");
        int[] nums5a = {1, 3};
        int[] nums5b = {2};
        System.out.println("   Input: " + Arrays.toString(nums5a) + ", " + Arrays.toString(nums5b));
        System.out.println("   Median: " + findMedianSortedArrays(nums5a, nums5b));
    }
}
