import java.util.*;

/**
 * PATTERN 12: TOP K ELEMENTS
 *
 * WHEN TO USE:
 * - Find K largest/smallest elements
 * - Find K most/least frequent elements
 * - Keywords: "top k", "k largest", "k smallest", "k frequent"
 *
 * HOW IT WORKS:
 * - Use Heap (Priority Queue) of size K
 * - For K largest: use min heap (smallest on top gets removed)
 * - For K smallest: use max heap (largest on top gets removed)
 * - Maintain heap size = K throughout
 *
 * WHY IT WORKS:
 * - Min heap of size K keeps K largest (removes smallest of K)
 * - Max heap of size K keeps K smallest (removes largest of K)
 *
 * ALTERNATIVE: QuickSelect (O(n) average, O(n²) worst)
 *
 * TIME COMPLEXITY: O(n log k) - n elements, heap size k
 * SPACE COMPLEXITY: O(k) - heap size
 */
public class Pattern12_TopKElements {

    // ==================== EXAMPLE 1: K Largest Elements ====================
    /**
     * Problem: Find K largest elements in array.
     *
     * Input: [3, 1, 5, 12, 2, 11], k = 3
     * Output: [5, 12, 11]
     *
     * APPROACH: Min heap of size K
     */
    public static List<Integer> findKLargest(int[] nums, int k) {
        // Min heap (smallest element on top)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // Add first k elements
        for (int i = 0; i < k; i++) {
            minHeap.offer(nums[i]);
        }

        // Process remaining elements
        for (int i = k; i < nums.length; i++) {
            // If current element larger than smallest in heap
            if (nums[i] > minHeap.peek()) {
                minHeap.poll(); // Remove smallest
                minHeap.offer(nums[i]); // Add current
            }
        }

        // Heap now contains K largest elements
        return new ArrayList<>(minHeap);
    }

    // ==================== EXAMPLE 2: Kth Largest Element ====================
    /**
     * Problem: Find Kth largest element.
     * LeetCode #215 (Kth Largest Element in an Array)
     *
     * Input: [3, 2, 1, 5, 6, 4], k = 2
     * Output: 5 (2nd largest)
     */
    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);

            // Keep heap size = k
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // Top of heap is kth largest
        return minHeap.peek();
    }

    // ==================== EXAMPLE 3: K Smallest Elements ====================
    /**
     * Problem: Find K smallest elements.
     *
     * APPROACH: Max heap of size K
     */
    public static List<Integer> findKSmallest(int[] nums, int k) {
        // Max heap (largest element on top)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);

        for (int i = 0; i < k; i++) {
            maxHeap.offer(nums[i]);
        }

        for (int i = k; i < nums.length; i++) {
            // If current element smaller than largest in heap
            if (nums[i] < maxHeap.peek()) {
                maxHeap.poll();
                maxHeap.offer(nums[i]);
            }
        }

        return new ArrayList<>(maxHeap);
    }

    // ==================== EXAMPLE 4: K Closest Points to Origin ====================
    /**
     * Problem: Find K closest points to origin (0, 0).
     * LeetCode #973 (K Closest Points to Origin)
     *
     * Input: points = [[1,3], [-2,2]], k = 1
     * Output: [[-2,2]] (closer to origin)
     */
    static class Point {
        int x, y;
        int distanceSquared;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
            this.distanceSquared = x * x + y * y;
        }
    }

    public static List<Point> kClosest(int[][] points, int k) {
        // Max heap by distance (farthest on top)
        PriorityQueue<Point> maxHeap = new PriorityQueue<>(
            (a, b) -> b.distanceSquared - a.distanceSquared
        );

        for (int[] point : points) {
            Point p = new Point(point[0], point[1]);
            maxHeap.offer(p);

            if (maxHeap.size() > k) {
                maxHeap.poll(); // Remove farthest
            }
        }

        return new ArrayList<>(maxHeap);
    }

    // ==================== EXAMPLE 5: Top K Frequent Elements ====================
    /**
     * Problem: Find K most frequent elements.
     * LeetCode #347 (Top K Frequent Elements)
     *
     * Input: nums = [1,1,1,2,2,3], k = 2
     * Output: [1, 2]
     */
    public static List<Integer> topKFrequent(int[] nums, int k) {
        // Count frequencies
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Min heap by frequency
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(
            (a, b) -> a.getValue() - b.getValue()
        );

        // Add to heap, maintain size k
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            minHeap.offer(entry);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // Extract numbers from heap
        List<Integer> result = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll().getKey());
        }

        return result;
    }

    // ==================== EXAMPLE 6: Frequency Sort ====================
    /**
     * Problem: Sort characters by frequency.
     * LeetCode #451 (Sort Characters By Frequency)
     *
     * Input: "tree"
     * Output: "eert" or "eetr" (e appears twice)
     */
    public static String frequencySort(String s) {
        // Count frequencies
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for (char c : s.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Max heap by frequency
        PriorityQueue<Map.Entry<Character, Integer>> maxHeap = new PriorityQueue<>(
            (a, b) -> b.getValue() - a.getValue()
        );

        maxHeap.addAll(frequencyMap.entrySet());

        // Build result
        StringBuilder result = new StringBuilder();
        while (!maxHeap.isEmpty()) {
            Map.Entry<Character, Integer> entry = maxHeap.poll();
            char c = entry.getKey();
            int count = entry.getValue();

            for (int i = 0; i < count; i++) {
                result.append(c);
            }
        }

        return result.toString();
    }

    // ==================== EXAMPLE 7: K Closest Numbers ====================
    /**
     * Problem: Find K closest numbers to target in sorted array.
     *
     * Input: arr = [5, 6, 7, 8, 9], target = 7, k = 3
     * Output: [6, 7, 8]
     */
    static class Entry {
        int num;
        int diff;

        Entry(int num, int diff) {
            this.num = num;
            this.diff = diff;
        }
    }

    public static List<Integer> findClosestElements(int[] arr, int k, int target) {
        // Max heap by distance to target
        PriorityQueue<Entry> maxHeap = new PriorityQueue<>(
            (a, b) -> b.diff != a.diff ? b.diff - a.diff : b.num - a.num
        );

        for (int num : arr) {
            maxHeap.offer(new Entry(num, Math.abs(num - target)));

            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        // Extract and sort result
        List<Integer> result = new ArrayList<>();
        while (!maxHeap.isEmpty()) {
            result.add(maxHeap.poll().num);
        }

        Collections.sort(result);
        return result;
    }

    // ==================== EXAMPLE 8: Reorganize String ====================
    /**
     * Problem: Reorganize string so no two adjacent chars are same.
     * LeetCode #767 (Reorganize String)
     *
     * Input: "aab"
     * Output: "aba"
     */
    public static String reorganizeString(String s) {
        // Count frequencies
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for (char c : s.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Max heap by frequency
        PriorityQueue<Map.Entry<Character, Integer>> maxHeap = new PriorityQueue<>(
            (a, b) -> b.getValue() - a.getValue()
        );

        maxHeap.addAll(frequencyMap.entrySet());

        // Build result
        StringBuilder result = new StringBuilder();
        Map.Entry<Character, Integer> prev = null;

        while (!maxHeap.isEmpty()) {
            Map.Entry<Character, Integer> current = maxHeap.poll();

            // Add previous back (it's safe now, we've added something between)
            if (prev != null && prev.getValue() > 0) {
                maxHeap.offer(prev);
            }

            // Add current character
            result.append(current.getKey());
            current.setValue(current.getValue() - 1);

            prev = current;
        }

        // If we couldn't use all characters, impossible
        if (result.length() != s.length()) {
            return "";
        }

        return result.toString();
    }

    // ==================== EXAMPLE 9: Kth Largest in Stream ====================
    /**
     * Problem: Design class to find Kth largest in stream.
     * LeetCode #703 (Kth Largest Element in a Stream)
     */
    static class KthLargest {
        PriorityQueue<Integer> minHeap;
        int k;

        public KthLargest(int k, int[] nums) {
            this.k = k;
            this.minHeap = new PriorityQueue<>();

            for (int num : nums) {
                add(num);
            }
        }

        public int add(int val) {
            minHeap.offer(val);

            if (minHeap.size() > k) {
                minHeap.poll();
            }

            return minHeap.peek();
        }
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 12: TOP K ELEMENTS ===\n");

        // Test 1: K Largest Elements
        System.out.println("1. Find K Largest Elements (k=3):");
        System.out.println("   Input: [3, 1, 5, 12, 2, 11]");
        System.out.println("   Output: " + findKLargest(new int[]{3, 1, 5, 12, 2, 11}, 3) + "\n");

        // Test 2: Kth Largest Element
        System.out.println("2. Kth Largest Element (k=2):");
        System.out.println("   Input: [3, 2, 1, 5, 6, 4]");
        System.out.println("   Output: " + findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2) + "\n");

        // Test 3: K Smallest Elements
        System.out.println("3. Find K Smallest Elements (k=3):");
        System.out.println("   Input: [3, 1, 5, 12, 2, 11]");
        System.out.println("   Output: " + findKSmallest(new int[]{3, 1, 5, 12, 2, 11}, 3) + "\n");

        // Test 4: K Closest Points
        System.out.println("4. K Closest Points to Origin (k=1):");
        System.out.println("   Input: [[1,3], [-2,2]]");
        List<Point> points = kClosest(new int[][]{{1, 3}, {-2, 2}}, 1);
        System.out.print("   Output: [");
        for (Point p : points) {
            System.out.print("[" + p.x + "," + p.y + "]");
        }
        System.out.println("]\n");

        // Test 5: Top K Frequent
        System.out.println("5. Top K Frequent Elements (k=2):");
        System.out.println("   Input: [1,1,1,2,2,3]");
        System.out.println("   Output: " + topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2) + "\n");

        // Test 6: Frequency Sort
        System.out.println("6. Sort Characters by Frequency:");
        System.out.println("   Input: \"tree\"");
        System.out.println("   Output: \"" + frequencySort("tree") + "\"\n");

        // Test 7: K Closest Numbers
        System.out.println("7. K Closest Numbers (k=3, target=7):");
        System.out.println("   Input: [5, 6, 7, 8, 9]");
        System.out.println("   Output: " + findClosestElements(new int[]{5, 6, 7, 8, 9}, 3, 7) + "\n");

        // Test 8: Reorganize String
        System.out.println("8. Reorganize String:");
        System.out.println("   Input: \"aab\"");
        System.out.println("   Output: \"" + reorganizeString("aab") + "\"\n");

        // Test 9: Kth Largest in Stream
        System.out.println("9. Kth Largest in Stream (k=3):");
        KthLargest kthLargest = new KthLargest(3, new int[]{4, 5, 8, 2});
        System.out.println("   Initial: [4, 5, 8, 2]");
        System.out.println("   Add 3: " + kthLargest.add(3));
        System.out.println("   Add 5: " + kthLargest.add(5));
        System.out.println("   Add 10: " + kthLargest.add(10));
    }
}
