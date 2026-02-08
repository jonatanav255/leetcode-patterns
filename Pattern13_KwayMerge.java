import java.util.*;

/**
 * PATTERN 13: K-WAY MERGE
 *
 * WHEN TO USE:
 * - Merge K sorted arrays/lists
 * - Find Kth smallest in matrix
 * - Problems involving multiple sorted sequences
 * - Keywords: "K sorted", "merge K", "K lists"
 *
 * HOW IT WORKS:
 * - Use Min Heap to track smallest element from each list
 * - Heap contains one element from each list (K elements max)
 * - Extract min, add its next element to heap
 * - Repeat until all elements processed
 *
 * WHY HEAP:
 * - Need to find minimum among K elements efficiently
 * - Heap does this in O(log K)
 * - Alternative would be O(K) scan each time
 *
 * TIME COMPLEXITY: O(N log K)
 * - N total elements across all lists
 * - log K for heap operations
 * SPACE COMPLEXITY: O(K) for heap
 */
public class Pattern13_KwayMerge {

    // ==================== ListNode Definition ====================
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // ==================== EXAMPLE 1: Merge K Sorted Lists ====================
    /**
     * Problem: Merge K sorted linked lists into one sorted list.
     * LeetCode #23 (Merge k Sorted Lists)
     *
     * Input: [[1->4->5], [1->3->4], [2->6]]
     * Output: 1->1->2->3->4->4->5->6
     *
     * APPROACH:
     * - Min heap with one node from each list
     * - Extract min, add its next to heap
     */
    public static ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }

        // Min heap by node value
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
            (a, b) -> a.val - b.val
        );

        // Add first node from each list
        for (ListNode head : lists) {
            if (head != null) {
                minHeap.offer(head);
            }
        }

        // Dummy head for result
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        // Process heap
        while (!minHeap.isEmpty()) {
            // Extract minimum node
            ListNode minNode = minHeap.poll();

            // Add to result
            current.next = minNode;
            current = current.next;

            // Add next node from same list
            if (minNode.next != null) {
                minHeap.offer(minNode.next);
            }
        }

        return dummy.next;
    }

    // ==================== EXAMPLE 2: Kth Smallest in Sorted Matrix ====================
    /**
     * Problem: Find Kth smallest element in row and column sorted matrix.
     * LeetCode #378 (Kth Smallest Element in a Sorted Matrix)
     *
     * Input: matrix = [[1, 5, 9],
     *                  [10, 11, 13],
     *                  [12, 13, 15]], k = 8
     * Output: 13
     */
    static class MatrixElement {
        int row;
        int col;
        int value;

        MatrixElement(int row, int col, int value) {
            this.row = row;
            this.col = col;
            this.value = value;
        }
    }

    public static int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;

        // Min heap
        PriorityQueue<MatrixElement> minHeap = new PriorityQueue<>(
            (a, b) -> a.value - b.value
        );

        // Add first element of each row
        for (int i = 0; i < Math.min(n, k); i++) {
            minHeap.offer(new MatrixElement(i, 0, matrix[i][0]));
        }

        // Extract k-1 elements
        MatrixElement element = null;
        for (int i = 0; i < k; i++) {
            element = minHeap.poll();

            // Add next element from same row
            if (element.col + 1 < n) {
                minHeap.offer(new MatrixElement(
                    element.row,
                    element.col + 1,
                    matrix[element.row][element.col + 1]
                ));
            }
        }

        return element.value;
    }

    // ==================== EXAMPLE 3: Smallest Range Covering Elements ====================
    /**
     * Problem: Find smallest range that includes at least one from each list.
     * LeetCode #632 (Smallest Range Covering Elements from K Lists)
     *
     * Input: [[4,10,15,24,26], [0,9,12,20], [5,18,22,30]]
     * Output: [20,24] (contains 20 from list 2, 24 from list 1, 22 from list 3)
     *
     * APPROACH:
     * - Use min heap with one element from each list
     * - Track max element in heap
     * - Range = [min, max]
     * - Advance min pointer, update range
     */
    static class Element {
        int value;
        int listIndex;
        int elementIndex;

        Element(int value, int listIndex, int elementIndex) {
            this.value = value;
            this.listIndex = listIndex;
            this.elementIndex = elementIndex;
        }
    }

    public static int[] smallestRange(List<List<Integer>> lists) {
        // Min heap
        PriorityQueue<Element> minHeap = new PriorityQueue<>(
            (a, b) -> a.value - b.value
        );

        int currentMax = Integer.MIN_VALUE;

        // Add first element from each list
        for (int i = 0; i < lists.size(); i++) {
            minHeap.offer(new Element(lists.get(i).get(0), i, 0));
            currentMax = Math.max(currentMax, lists.get(i).get(0));
        }

        // Track smallest range
        int rangeStart = 0;
        int rangeEnd = Integer.MAX_VALUE;

        // Process heap
        while (minHeap.size() == lists.size()) {
            Element minElement = minHeap.poll();

            // Update range if current is smaller
            if (currentMax - minElement.value < rangeEnd - rangeStart) {
                rangeStart = minElement.value;
                rangeEnd = currentMax;
            }

            // Move to next element in same list
            if (minElement.elementIndex + 1 < lists.get(minElement.listIndex).size()) {
                int nextValue = lists.get(minElement.listIndex).get(minElement.elementIndex + 1);
                minHeap.offer(new Element(
                    nextValue,
                    minElement.listIndex,
                    minElement.elementIndex + 1
                ));
                currentMax = Math.max(currentMax, nextValue);
            }
            // If any list exhausted, we can't maintain coverage
        }

        return new int[]{rangeStart, rangeEnd};
    }

    // ==================== EXAMPLE 4: Merge K Sorted Arrays ====================
    /**
     * Problem: Merge K sorted arrays into one.
     *
     * Input: [[1, 3, 5], [2, 4, 6], [0, 9, 10]]
     * Output: [0, 1, 2, 3, 4, 5, 6, 9, 10]
     */
    static class ArrayElement {
        int value;
        int arrayIndex;
        int elementIndex;

        ArrayElement(int value, int arrayIndex, int elementIndex) {
            this.value = value;
            this.arrayIndex = arrayIndex;
            this.elementIndex = elementIndex;
        }
    }

    public static List<Integer> mergeKSortedArrays(List<int[]> arrays) {
        List<Integer> result = new ArrayList<>();

        // Min heap
        PriorityQueue<ArrayElement> minHeap = new PriorityQueue<>(
            (a, b) -> a.value - b.value
        );

        // Add first element from each array
        for (int i = 0; i < arrays.size(); i++) {
            if (arrays.get(i).length > 0) {
                minHeap.offer(new ArrayElement(arrays.get(i)[0], i, 0));
            }
        }

        // Extract elements
        while (!minHeap.isEmpty()) {
            ArrayElement element = minHeap.poll();
            result.add(element.value);

            // Add next element from same array
            if (element.elementIndex + 1 < arrays.get(element.arrayIndex).length) {
                minHeap.offer(new ArrayElement(
                    arrays.get(element.arrayIndex)[element.elementIndex + 1],
                    element.arrayIndex,
                    element.elementIndex + 1
                ));
            }
        }

        return result;
    }

    // ==================== EXAMPLE 5: Find K Pairs with Smallest Sums ====================
    /**
     * Problem: Find K pairs with smallest sums from two arrays.
     * LeetCode #373 (Find K Pairs with Smallest Sums)
     *
     * Input: nums1 = [1,7,11], nums2 = [2,4,6], k = 3
     * Output: [[1,2], [1,4], [1,6]]
     */
    static class Pair {
        int index1;
        int index2;
        int sum;

        Pair(int index1, int index2, int sum) {
            this.index1 = index1;
            this.index2 = index2;
            this.sum = sum;
        }
    }

    public static List<int[]> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<int[]> result = new ArrayList<>();

        if (nums1.length == 0 || nums2.length == 0 || k == 0) {
            return result;
        }

        // Min heap by sum
        PriorityQueue<Pair> minHeap = new PriorityQueue<>(
            (a, b) -> a.sum - b.sum
        );

        // Add pairs with first element of nums2
        for (int i = 0; i < Math.min(nums1.length, k); i++) {
            minHeap.offer(new Pair(i, 0, nums1[i] + nums2[0]));
        }

        // Extract k pairs
        while (k > 0 && !minHeap.isEmpty()) {
            Pair pair = minHeap.poll();
            result.add(new int[]{nums1[pair.index1], nums2[pair.index2]});
            k--;

            // Add next pair from same nums1 element
            if (pair.index2 + 1 < nums2.length) {
                minHeap.offer(new Pair(
                    pair.index1,
                    pair.index2 + 1,
                    nums1[pair.index1] + nums2[pair.index2 + 1]
                ));
            }
        }

        return result;
    }

    // ==================== Helper: Create LinkedList ====================
    private static ListNode createList(int[] values) {
        if (values.length == 0) return null;

        ListNode head = new ListNode(values[0]);
        ListNode current = head;

        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }

        return head;
    }

    // ==================== Helper: Print LinkedList ====================
    private static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 13: K-WAY MERGE ===\n");

        // Test 1: Merge K Sorted Lists
        System.out.println("1. Merge K Sorted Lists:");
        ListNode[] lists1 = {
            createList(new int[]{1, 4, 5}),
            createList(new int[]{1, 3, 4}),
            createList(new int[]{2, 6})
        };
        System.out.println("   Input: [1->4->5], [1->3->4], [2->6]");
        System.out.print("   Output: ");
        printList(mergeKLists(lists1));
        System.out.println();

        // Test 2: Kth Smallest in Matrix
        System.out.println("2. Kth Smallest in Sorted Matrix (k=8):");
        int[][] matrix = {{1, 5, 9}, {10, 11, 13}, {12, 13, 15}};
        System.out.println("   Matrix: [[1,5,9], [10,11,13], [12,13,15]]");
        System.out.println("   Output: " + kthSmallest(matrix, 8) + "\n");

        // Test 3: Smallest Range
        System.out.println("3. Smallest Range Covering Elements:");
        List<List<Integer>> lists3 = Arrays.asList(
            Arrays.asList(4, 10, 15, 24, 26),
            Arrays.asList(0, 9, 12, 20),
            Arrays.asList(5, 18, 22, 30)
        );
        System.out.println("   Input: [[4,10,15,24,26], [0,9,12,20], [5,18,22,30]]");
        System.out.println("   Output: " + Arrays.toString(smallestRange(lists3)) + "\n");

        // Test 4: Merge K Sorted Arrays
        System.out.println("4. Merge K Sorted Arrays:");
        List<int[]> arrays = Arrays.asList(
            new int[]{1, 3, 5},
            new int[]{2, 4, 6},
            new int[]{0, 9, 10}
        );
        System.out.println("   Input: [[1,3,5], [2,4,6], [0,9,10]]");
        System.out.println("   Output: " + mergeKSortedArrays(arrays) + "\n");

        // Test 5: K Pairs with Smallest Sums
        System.out.println("5. Find K Pairs with Smallest Sums (k=3):");
        int[] nums1 = {1, 7, 11};
        int[] nums2 = {2, 4, 6};
        System.out.println("   nums1: " + Arrays.toString(nums1));
        System.out.println("   nums2: " + Arrays.toString(nums2));
        List<int[]> pairs = kSmallestPairs(nums1, nums2, 3);
        System.out.print("   Output: [");
        for (int i = 0; i < pairs.size(); i++) {
            System.out.print(Arrays.toString(pairs.get(i)));
            if (i < pairs.size() - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
