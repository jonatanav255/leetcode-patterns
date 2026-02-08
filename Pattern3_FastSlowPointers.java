/**
 * PATTERN 3: FAST & SLOW POINTERS (Floyd's Cycle Detection)
 *
 * WHEN TO USE:
 * - Detect cycles in LinkedList
 * - Find middle of LinkedList
 * - Find Nth node from end
 * - Check if LinkedList is palindrome
 * - Any problem involving LinkedList where you need to detect position/cycle
 *
 * HOW IT WORKS:
 * - Use two pointers moving at different speeds
 * - Slow pointer: moves 1 step at a time
 * - Fast pointer: moves 2 steps at a time
 * - If there's a cycle, they will meet
 * - If no cycle, fast reaches end (null)
 *
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1) - no extra data structures
 */
public class Pattern3_FastSlowPointers {

    // ==================== LinkedList Node Definition ====================
    static class ListNode {
        int value;
        ListNode next;

        ListNode(int value) {
            this.value = value;
            this.next = null;
        }
    }

    // ==================== EXAMPLE 1: LinkedList Cycle Detection ====================
    /**
     * Problem: Detect if LinkedList has a cycle.
     * LeetCode #141 (Linked List Cycle)
     *
     * Input: head -> 1 -> 2 -> 3 -> 4 -> 5
     *                          ^         |
     *                          |_________|
     * Output: true
     *
     * APPROACH:
     * - Fast pointer moves 2 steps, slow moves 1 step
     * - If they meet, there's a cycle
     * - If fast reaches null, no cycle
     */
    public static boolean hasCycle(ListNode head) {
        // Initialize both pointers at head
        ListNode slow = head;
        ListNode fast = head;

        // Move until fast reaches end
        while (fast != null && fast.next != null) {
            slow = slow.next;         // Move 1 step
            fast = fast.next.next;    // Move 2 steps

            // If pointers meet, cycle exists
            if (slow == fast) {
                return true;
            }
        }

        // Fast reached end, no cycle
        return false;
    }

    // ==================== EXAMPLE 2: Find Cycle Start ====================
    /**
     * Problem: Find the start node of cycle in LinkedList.
     * LeetCode #142 (Linked List Cycle II)
     *
     * Input: Same as above
     * Output: Node with value 3 (cycle starts here)
     *
     * MATHEMATICAL PROOF:
     * - Let's say head to cycle start = k nodes
     * - Cycle length = C
     * - When pointers meet, slow traveled 'k + m' (m nodes into cycle)
     * - Fast traveled 2 * (k + m)
     * - Since fast is also in cycle: 2(k + m) = k + m + nC (n = full cycles)
     * - Simplifying: k = nC - m
     * - This means: distance from head to start = distance from meeting point to start
     *
     * ALGORITHM:
     * 1. Find meeting point using fast/slow
     * 2. Move one pointer to head
     * 3. Move both at same speed (1 step)
     * 4. Where they meet is cycle start
     */
    public static ListNode findCycleStart(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Find if cycle exists and meeting point
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                // Cycle found, now find start
                return findStart(head, slow);
            }
        }

        return null; // No cycle
    }

    /**
     * Helper: Find cycle start given head and meeting point
     */
    private static ListNode findStart(ListNode head, ListNode meetingPoint) {
        ListNode pointer1 = head;
        ListNode pointer2 = meetingPoint;

        // Move both at same speed
        while (pointer1 != pointer2) {
            pointer1 = pointer1.next;
            pointer2 = pointer2.next;
        }

        return pointer1; // This is the cycle start
    }

    // ==================== EXAMPLE 3: Happy Number ====================
    /**
     * Problem: Check if a number is "happy".
     * A happy number is one where repeatedly replacing with sum of squares
     * of digits eventually leads to 1.
     *
     * LeetCode #202 (Happy Number)
     *
     * Input: n = 23
     * Process: 23 -> 2²+3² = 13 -> 1²+3² = 10 -> 1²+0² = 1
     * Output: true
     *
     * KEY INSIGHT: If not happy, it will cycle. Use fast/slow to detect cycle!
     */
    public static boolean isHappyNumber(int num) {
        int slow = num;
        int fast = num;

        // Use fast/slow pattern to detect cycle
        do {
            slow = findSquareSum(slow);              // Move 1 step
            fast = findSquareSum(findSquareSum(fast)); // Move 2 steps

            // If we reach 1, it's happy
            if (slow == 1 || fast == 1) {
                return true;
            }
        } while (slow != fast); // Continue until they meet (cycle detected)

        // If we exit loop, cycle detected (not happy)
        return false;
    }

    /**
     * Helper: Calculate sum of squares of digits
     */
    private static int findSquareSum(int num) {
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;  // Get last digit
            sum += digit * digit;   // Add square
            num = num / 10;         // Remove last digit
        }
        return sum;
    }

    // ==================== EXAMPLE 4: Middle of LinkedList ====================
    /**
     * Problem: Find middle node of LinkedList.
     * LeetCode #876 (Middle of the Linked List)
     *
     * Input: 1 -> 2 -> 3 -> 4 -> 5
     * Output: Node with value 3
     *
     * Input: 1 -> 2 -> 3 -> 4 -> 5 -> 6
     * Output: Node with value 4 (when even, return second middle)
     *
     * APPROACH:
     * - When fast reaches end, slow will be at middle
     */
    public static ListNode findMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Fast moves 2x speed of slow
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Slow is now at middle
        return slow;
    }

    // ==================== EXAMPLE 5: Palindrome LinkedList ====================
    /**
     * Problem: Check if LinkedList is palindrome.
     * LeetCode #234 (Palindrome Linked List)
     *
     * Input: 2 -> 4 -> 6 -> 4 -> 2
     * Output: true
     *
     * APPROACH:
     * 1. Find middle using fast/slow
     * 2. Reverse second half
     * 3. Compare first half with reversed second half
     */
    public static boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }

        // Step 1: Find middle
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse second half (from middle)
        ListNode secondHalfHead = reverse(slow);
        ListNode copySecondHalf = secondHalfHead; // Keep copy to restore later

        // Step 3: Compare first and second half
        ListNode firstHalf = head;
        while (secondHalfHead != null) {
            if (firstHalf.value != secondHalfHead.value) {
                return false; // Not palindrome
            }
            firstHalf = firstHalf.next;
            secondHalfHead = secondHalfHead.next;
        }

        // Optional: Restore original list by reversing second half again
        reverse(copySecondHalf);

        return true;
    }

    /**
     * Helper: Reverse a LinkedList
     */
    private static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode current = head;

        while (current != null) {
            ListNode next = current.next; // Save next
            current.next = prev;          // Reverse link
            prev = current;               // Move prev forward
            current = next;               // Move current forward
        }

        return prev; // New head
    }

    // ==================== EXAMPLE 6: Cycle Length ====================
    /**
     * Problem: Find length of cycle in LinkedList.
     *
     * Input: 1 -> 2 -> 3 -> 4 -> 5 -> 6
     *                  ^              |
     *                  |______________|
     * Output: 4 (nodes 3, 4, 5, 6 form cycle)
     *
     * APPROACH:
     * - Find meeting point
     * - Keep one pointer fixed, move other until they meet again
     * - Count steps = cycle length
     */
    public static int findCycleLength(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Find cycle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                // Cycle found, calculate length
                return calculateLength(slow);
            }
        }

        return 0; // No cycle
    }

    /**
     * Helper: Calculate cycle length from meeting point
     */
    private static int calculateLength(ListNode node) {
        ListNode current = node;
        int length = 0;

        // Move around cycle until we return to same node
        do {
            current = current.next;
            length++;
        } while (current != node);

        return length;
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 3: FAST & SLOW POINTERS ===\n");

        // Test 1: Cycle Detection
        System.out.println("1. LinkedList Cycle Detection:");
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(3);
        head1.next.next.next = new ListNode(4);
        head1.next.next.next.next = new ListNode(5);
        head1.next.next.next.next.next = head1.next.next; // Create cycle
        System.out.println("   Input: 1 -> 2 -> 3 -> 4 -> 5 -> (back to 3)");
        System.out.println("   Has Cycle: " + hasCycle(head1));
        System.out.println("   Cycle Start: " + findCycleStart(head1).value);
        System.out.println("   Cycle Length: " + findCycleLength(head1) + "\n");

        // Test 2: Happy Number
        System.out.println("2. Happy Number:");
        System.out.println("   Input: 23");
        System.out.println("   Is Happy: " + isHappyNumber(23));
        System.out.println("   Process: 23 -> 13 -> 10 -> 1");
        System.out.println("   Input: 12");
        System.out.println("   Is Happy: " + isHappyNumber(12) + " (cycles)\n");

        // Test 3: Middle of LinkedList
        System.out.println("3. Middle of LinkedList:");
        ListNode head3 = new ListNode(1);
        head3.next = new ListNode(2);
        head3.next.next = new ListNode(3);
        head3.next.next.next = new ListNode(4);
        head3.next.next.next.next = new ListNode(5);
        System.out.println("   Input: 1 -> 2 -> 3 -> 4 -> 5");
        System.out.println("   Middle: " + findMiddle(head3).value + "\n");

        // Test 4: Palindrome LinkedList
        System.out.println("4. Palindrome LinkedList:");
        ListNode head4 = new ListNode(2);
        head4.next = new ListNode(4);
        head4.next.next = new ListNode(6);
        head4.next.next.next = new ListNode(4);
        head4.next.next.next.next = new ListNode(2);
        System.out.println("   Input: 2 -> 4 -> 6 -> 4 -> 2");
        System.out.println("   Is Palindrome: " + isPalindrome(head4));

        ListNode head5 = new ListNode(2);
        head5.next = new ListNode(4);
        head5.next.next = new ListNode(6);
        System.out.println("   Input: 2 -> 4 -> 6");
        System.out.println("   Is Palindrome: " + isPalindrome(head5));
    }
}
