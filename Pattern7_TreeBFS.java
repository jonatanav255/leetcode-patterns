import java.util.*;

/**
 * PATTERN 7: TREE BREADTH FIRST SEARCH (BFS)
 *
 * WHEN TO USE:
 * - Need to traverse tree level by level
 * - Find shortest path in tree
 * - Problems involving tree levels
 * - Keywords: "level order", "level by level", "breadth first"
 *
 * HOW IT WORKS:
 * - Use a Queue to store nodes at each level
 * - Process all nodes at current level before moving to next
 * - Algorithm:
 *   1. Add root to queue
 *   2. While queue not empty:
 *      - Get level size (nodes in current level)
 *      - Process all nodes in current level
 *      - Add their children to queue for next level
 *
 * TIME COMPLEXITY: O(n) - visit each node once
 * SPACE COMPLEXITY: O(n) - queue can hold up to n/2 nodes (last level)
 */
public class Pattern7_TreeBFS {

    // ==================== TreeNode Definition ====================
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }

    // ==================== EXAMPLE 1: Level Order Traversal ====================
    /**
     * Problem: Return level order traversal of binary tree.
     * LeetCode #102 (Binary Tree Level Order Traversal)
     *
     * Input:      1
     *           /   \
     *          2     3
     *         / \   / \
     *        4   5 6   7
     *
     * Output: [[1], [2, 3], [4, 5, 6, 7]]
     */
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size(); // Number of nodes in current level
            List<Integer> currentLevel = new ArrayList<>();

            // Process all nodes in current level
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);

                // Add children to queue for next level
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }

            result.add(currentLevel);
        }

        return result;
    }

    // ==================== EXAMPLE 2: Reverse Level Order Traversal ====================
    /**
     * Problem: Return level order traversal bottom to top.
     * LeetCode #107 (Binary Tree Level Order Traversal II)
     *
     * Input: Same tree as above
     * Output: [[4, 5, 6, 7], [2, 3], [1]]
     *
     * APPROACH: Same as level order, but add levels to front of result
     */
    public static List<List<Integer>> reverseLevelOrder(TreeNode root) {
        List<List<Integer>> result = new LinkedList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }

            // Add to front of list (reverse order)
            result.add(0, currentLevel);
        }

        return result;
    }

    // ==================== EXAMPLE 3: Zigzag Traversal ====================
    /**
     * Problem: Traverse tree in zigzag pattern (left-to-right, then right-to-left).
     * LeetCode #103 (Binary Tree Zigzag Level Order Traversal)
     *
     * Input: Same tree
     * Output: [[1], [3, 2], [4, 5, 6, 7]]
     */
    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        boolean leftToRight = true; // Direction flag

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();

                // Add to front or back based on direction
                if (leftToRight) {
                    currentLevel.add(node.val);
                } else {
                    currentLevel.add(0, node.val); // Add to front
                }

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }

            result.add(currentLevel);
            leftToRight = !leftToRight; // Flip direction
        }

        return result;
    }

    // ==================== EXAMPLE 4: Level Averages ====================
    /**
     * Problem: Find average value of each level.
     * LeetCode #637 (Average of Levels in Binary Tree)
     *
     * Input: Same tree
     * Output: [1.0, 2.5, 5.5]
     */
    public static List<Double> levelAverages(TreeNode root) {
        List<Double> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            double sum = 0;

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                sum += node.val;

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }

            // Calculate and add average
            result.add(sum / levelSize);
        }

        return result;
    }

    // ==================== EXAMPLE 5: Minimum Depth ====================
    /**
     * Problem: Find minimum depth (shortest path from root to leaf).
     * LeetCode #111 (Minimum Depth of Binary Tree)
     *
     * Input:     1
     *          /   \
     *         2     3
     *        /
     *       4
     *
     * Output: 2 (path 1->3)
     *
     * APPROACH: Use BFS, return depth when first leaf is found
     */
    public static int minDepth(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int depth = 0;

        while (!queue.isEmpty()) {
            depth++;
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();

                // If leaf node found, return current depth
                if (node.left == null && node.right == null) {
                    return depth;
                }

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }

        return depth;
    }

    // ==================== EXAMPLE 6: Maximum Depth ====================
    /**
     * Problem: Find maximum depth (longest path from root to leaf).
     * LeetCode #104 (Maximum Depth of Binary Tree)
     *
     * APPROACH: Count total levels in BFS
     */
    public static int maxDepth(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int maxDepth = 0;

        while (!queue.isEmpty()) {
            maxDepth++;
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }

        return maxDepth;
    }

    // ==================== EXAMPLE 7: Level Order Successor ====================
    /**
     * Problem: Find level order successor of a given node.
     *
     * Input: Tree and key = 3
     * Output: 4 (next node in level order)
     *
     * APPROACH: Do level order, return node after key
     */
    public static TreeNode findSuccessor(TreeNode root, int key) {
        if (root == null) return null;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            if (node.left != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);

            // If this is the key node, next in queue is successor
            if (node.val == key) {
                return queue.peek(); // Next node in level order
            }
        }

        return null;
    }

    // ==================== EXAMPLE 8: Connect Level Order Siblings ====================
    /**
     * Problem: Connect all nodes at same level.
     * LeetCode #116 (Populating Next Right Pointers in Each Node)
     *
     * APPROACH: Use level order, connect nodes in same level
     */
    static class TreeNodeWithNext {
        int val;
        TreeNodeWithNext left;
        TreeNodeWithNext right;
        TreeNodeWithNext next;

        TreeNodeWithNext(int val) {
            this.val = val;
        }
    }

    public static void connectLevelOrderSiblings(TreeNodeWithNext root) {
        if (root == null) return;

        Queue<TreeNodeWithNext> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            TreeNodeWithNext prev = null;

            for (int i = 0; i < levelSize; i++) {
                TreeNodeWithNext node = queue.poll();

                // Connect previous node to current
                if (prev != null) {
                    prev.next = node;
                }
                prev = node;

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }

            // Last node in level points to null (already null by default)
        }
    }

    // ==================== EXAMPLE 9: Right View of Tree ====================
    /**
     * Problem: Return rightmost node at each level.
     * LeetCode #199 (Binary Tree Right Side View)
     *
     * Input:     1
     *          /   \
     *         2     3
     *        / \     \
     *       4   5     6
     *
     * Output: [1, 3, 6]
     */
    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();

                // If this is last node in level, add to result
                if (i == levelSize - 1) {
                    result.add(node.val);
                }

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }

        return result;
    }

    // ==================== Helper: Create Sample Tree ====================
    private static TreeNode createSampleTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        return root;
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 7: TREE BREADTH FIRST SEARCH ===\n");

        TreeNode root = createSampleTree();
        System.out.println("Sample Tree:");
        System.out.println("      1");
        System.out.println("    /   \\");
        System.out.println("   2     3");
        System.out.println("  / \\   / \\");
        System.out.println(" 4   5 6   7\n");

        // Test 1: Level Order
        System.out.println("1. Level Order Traversal:");
        System.out.println("   Output: " + levelOrder(root) + "\n");

        // Test 2: Reverse Level Order
        System.out.println("2. Reverse Level Order:");
        System.out.println("   Output: " + reverseLevelOrder(root) + "\n");

        // Test 3: Zigzag
        System.out.println("3. Zigzag Traversal:");
        System.out.println("   Output: " + zigzagLevelOrder(root) + "\n");

        // Test 4: Level Averages
        System.out.println("4. Level Averages:");
        System.out.println("   Output: " + levelAverages(root) + "\n");

        // Test 5: Minimum Depth
        System.out.println("5. Minimum Depth:");
        System.out.println("   Output: " + minDepth(root) + "\n");

        // Test 6: Maximum Depth
        System.out.println("6. Maximum Depth:");
        System.out.println("   Output: " + maxDepth(root) + "\n");

        // Test 7: Level Order Successor
        System.out.println("7. Level Order Successor of 3:");
        TreeNode successor = findSuccessor(root, 3);
        System.out.println("   Output: " + (successor != null ? successor.val : "null") + "\n");

        // Test 8: Right Side View
        System.out.println("8. Right Side View:");
        System.out.println("   Output: " + rightSideView(root));
    }
}
