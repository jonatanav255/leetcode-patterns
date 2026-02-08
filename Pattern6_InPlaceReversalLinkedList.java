/**
 * PATTERN 6: IN-PLACE REVERSAL OF LINKEDLIST
 *
 * WHEN TO USE:
 * - Need to reverse entire LinkedList or part of it
 * - Rearrange LinkedList in specific order
 * - Want O(1) space (in-place reversal)
 * - Keywords: "reverse", "LinkedList", "in-place"
 *
 * HOW IT WORKS:
 * - Use three pointers: previous, current, next
 * - Iterate through list and reverse links
 * - Previous becomes new head after reversal
 *
 * CORE ALGORITHM:
 * 1. Save next node (to not lose rest of list)
 * 2. Reverse current node's link to point to previous
 * 3. Move previous and current one step forward
 * 4. Repeat until current is null
 *
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1) - only using pointers
 */
public class Pattern6_InPlaceReversalLinkedList {

    // ==================== LinkedList Node Definition ====================
    static class ListNode {
        int value;
        ListNode next;

        ListNode(int value) {
            this.value = value;
            this.next = null;
        }
    }

    // ==================== EXAMPLE 1: Reverse Entire LinkedList ====================
    /**
     * Problem: Reverse a LinkedList.
     * LeetCode #206 (Reverse Linked List)
     *
     * Input: 1 -> 2 -> 3 -> 4 -> 5
     * Output: 5 -> 4 -> 3 -> 2 -> 1
     *
     * APPROACH:
     * - Use three pointers: prev, current, next
     * - Reverse direction of each link
     */
    public static ListNode reverse(ListNode head) {
        ListNode prev = null;      // Will become new tail
        ListNode current = head;   // Current node being processed

        while (current != null) {
            // Step 1: Save next node
            ListNode next = current.next;

            // Step 2: Reverse link
            current.next = prev;

            // Step 3: Move pointers forward
            prev = current;
            current = next;
        }

        // prev is now the new head
        return prev;
    }

    // ==================== EXAMPLE 2: Reverse Sub-list ====================
    /**
     * Problem: Reverse LinkedList from position p to q.
     * LeetCode #92 (Reverse Linked List II)
     *
     * Input: 1 -> 2 -> 3 -> 4 -> 5, p=2, q=4
     * Output: 1 -> 4 -> 3 -> 2 -> 5
     * Explanation: Reverse nodes from position 2 to 4
     *
     * APPROACH:
     * 1. Skip first p-1 nodes
     * 2. Reverse next (q-p+1) nodes
     * 3. Connect reversed portion with rest of list
     */
    public static ListNode reverseBetween(ListNode head, int p, int q) {
        if (p == q) return head;

        // Step 1: Skip first p-1 nodes
        ListNode current = head;
        ListNode prev = null;

        for (int i = 0; i < p - 1 && current != null; i++) {
            prev = current;
            current = current.next;
        }

        // Save connections
        ListNode lastNodeBeforeReverse = prev;  // Node before position p
        ListNode lastNodeOfReverse = current;   // Will become last node after reverse

        // Step 2: Reverse nodes from p to q
        for (int i = 0; i < q - p + 1 && current != null; i++) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        // Step 3: Connect reversed portion
        if (lastNodeBeforeReverse != null) {
            lastNodeBeforeReverse.next = prev; // Connect to new first of reversed
        } else {
            head = prev; // If p=1, change head
        }

        lastNodeOfReverse.next = current; // Connect to rest of list

        return head;
    }

    // ==================== EXAMPLE 3: Reverse Every K-element Sub-list ====================
    /**
     * Problem: Reverse every k nodes in LinkedList.
     * LeetCode #25 (Reverse Nodes in k-Group)
     *
     * Input: 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8, k=3
     * Output: 3 -> 2 -> 1 -> 6 -> 5 -> 4 -> 7 -> 8
     * Explanation: Reverse first 3, then next 3, leave remaining (< k)
     */
    public static ListNode reverseKGroup(ListNode head, int k) {
        if (k <= 1 || head == null) return head;

        ListNode current = head;
        ListNode prev = null;

        while (current != null) {
            ListNode lastNodeBeforeReverse = prev;
            ListNode lastNodeOfReverse = current;

            // Check if we have k nodes remaining
            ListNode temp = current;
            int count = 0;
            while (temp != null && count < k) {
                temp = temp.next;
                count++;
            }

            // If less than k nodes remaining, don't reverse
            if (count < k) {
                if (lastNodeBeforeReverse != null) {
                    lastNodeBeforeReverse.next = current;
                }
                break;
            }

            // Reverse k nodes
            for (int i = 0; i < k && current != null; i++) {
                ListNode next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }

            // Connect reversed portion
            if (lastNodeBeforeReverse != null) {
                lastNodeBeforeReverse.next = prev;
            } else {
                head = prev; // First group, update head
            }

            lastNodeOfReverse.next = current;
            prev = lastNodeOfReverse;
        }

        return head;
    }

    // ==================== EXAMPLE 4: Reverse Alternating K-element Sub-list ====================
    /**
     * Problem: Reverse alternating k nodes.
     *
     * Input: 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8, k=2
     * Output: 2 -> 1 -> 3 -> 4 -> 6 -> 5 -> 7 -> 8
     * Explanation: Reverse first 2, skip next 2, reverse next 2, skip last 2
     */
    public static ListNode reverseAlternateKGroup(ListNode head, int k) {
        if (k <= 1 || head == null) return head;

        ListNode current = head;
        ListNode prev = null;

        while (current != null) {
            ListNode lastNodeBeforeReverse = prev;
            ListNode lastNodeOfReverse = current;

            // Phase 1: Reverse k nodes
            for (int i = 0; i < k && current != null; i++) {
                ListNode next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }

            // Connect reversed portion
            if (lastNodeBeforeReverse != null) {
                lastNodeBeforeReverse.next = prev;
            } else {
                head = prev;
            }

            lastNodeOfReverse.next = current;
            prev = lastNodeOfReverse;

            // Phase 2: Skip k nodes
            for (int i = 0; i < k && current != null; i++) {
                prev = current;
                current = current.next;
            }
        }

        return head;
    }

    // ==================== EXAMPLE 5: Rotate LinkedList ====================
    /**
     * Problem: Rotate LinkedList to the right by k places.
     * LeetCode #61 (Rotate List)
     *
     * Input: 1 -> 2 -> 3 -> 4 -> 5, k=2
     * Output: 4 -> 5 -> 1 -> 2 -> 3
     *
     * APPROACH:
     * 1. Find length and connect tail to head (make circular)
     * 2. Find new tail at position (length - k)
     * 3. Break circle at new tail
     */
    public static ListNode rotate(ListNode head, int k) {
        if (head == null || head.next == null || k <= 0) {
            return head;
        }

        // Step 1: Find length and tail
        ListNode lastNode = head;
        int length = 1;

        while (lastNode.next != null) {
            lastNode = lastNode.next;
            length++;
        }

        // Connect tail to head (circular)
        lastNode.next = head;

        // Step 2: Calculate rotations needed
        k = k % length; // Handle k > length
        int skipNodes = length - k;

        // Step 3: Find new tail
        ListNode newTail = head;
        for (int i = 0; i < skipNodes - 1; i++) {
            newTail = newTail.next;
        }

        // Step 4: Break circle
        head = newTail.next;
        newTail.next = null;

        return head;
    }

    // ==================== EXAMPLE 6: Reorder List ====================
    /**
     * Problem: Reorder list to: L0 → Ln → L1 → Ln-1 → L2 → Ln-2 → ...
     * LeetCode #143 (Reorder List)
     *
     * Input: 1 -> 2 -> 3 -> 4 -> 5
     * Output: 1 -> 5 -> 2 -> 4 -> 3
     *
     * APPROACH:
     * 1. Find middle
     * 2. Reverse second half
     * 3. Merge two halves alternately
     */
    public static void reorder(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }

        // Step 1: Find middle using fast/slow pointers
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse second half
        ListNode secondHalfHead = reverse(slow);
        ListNode firstHalfHead = head;

        // Step 3: Merge two halves
        while (firstHalfHead != null && secondHalfHead != null) {
            // Save next pointers
            ListNode firstNext = firstHalfHead.next;
            ListNode secondNext = secondHalfHead.next;

            // Connect nodes
            firstHalfHead.next = secondHalfHead;

            // If this is the last node of first half, break
            if (firstNext == null) {
                break;
            }

            secondHalfHead.next = firstNext;

            // Move to next pair
            firstHalfHead = firstNext;
            secondHalfHead = secondNext;
        }

        // Terminate list
        if (firstHalfHead != null) {
            firstHalfHead.next = null;
        }
    }

    // ==================== Helper: Print List ====================
    private static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.value);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }

    // ==================== Helper: Create List ====================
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

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 6: IN-PLACE REVERSAL OF LINKEDLIST ===\n");

        // Test 1: Reverse Entire List
        System.out.println("1. Reverse Entire LinkedList:");
        ListNode head1 = createList(new int[]{1, 2, 3, 4, 5});
        System.out.print("   Input:  ");
        printList(head1);
        head1 = reverse(head1);
        System.out.print("   Output: ");
        printList(head1);
        System.out.println();

        // Test 2: Reverse Sub-list
        System.out.println("2. Reverse Sub-list (p=2, q=4):");
        ListNode head2 = createList(new int[]{1, 2, 3, 4, 5});
        System.out.print("   Input:  ");
        printList(head2);
        head2 = reverseBetween(head2, 2, 4);
        System.out.print("   Output: ");
        printList(head2);
        System.out.println();

        // Test 3: Reverse K-Group
        System.out.println("3. Reverse Every K-element Sub-list (k=3):");
        ListNode head3 = createList(new int[]{1, 2, 3, 4, 5, 6, 7, 8});
        System.out.print("   Input:  ");
        printList(head3);
        head3 = reverseKGroup(head3, 3);
        System.out.print("   Output: ");
        printList(head3);
        System.out.println();

        // Test 4: Reverse Alternate K-Group
        System.out.println("4. Reverse Alternating K-element Sub-list (k=2):");
        ListNode head4 = createList(new int[]{1, 2, 3, 4, 5, 6, 7, 8});
        System.out.print("   Input:  ");
        printList(head4);
        head4 = reverseAlternateKGroup(head4, 2);
        System.out.print("   Output: ");
        printList(head4);
        System.out.println();

        // Test 5: Rotate List
        System.out.println("5. Rotate LinkedList (k=2):");
        ListNode head5 = createList(new int[]{1, 2, 3, 4, 5});
        System.out.print("   Input:  ");
        printList(head5);
        head5 = rotate(head5, 2);
        System.out.print("   Output: ");
        printList(head5);
        System.out.println();

        // Test 6: Reorder List
        System.out.println("6. Reorder List:");
        ListNode head6 = createList(new int[]{1, 2, 3, 4, 5});
        System.out.print("   Input:  ");
        printList(head6);
        reorder(head6);
        System.out.print("   Output: ");
        printList(head6);
    }
}
