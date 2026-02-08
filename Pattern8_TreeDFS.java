import java.util.*;

/**
 * PATTERN 8: TREE DEPTH FIRST SEARCH (DFS)
 *
 * WHEN TO USE:
 * - Need to explore all paths in tree
 * - Find path with specific sum
 * - Count paths, find diameter, etc.
 * - Problems involving root-to-leaf paths
 * - Keywords: "path", "root to leaf", "sum", "diameter"
 *
 * HOW IT WORKS:
 * - Use recursion (or stack for iterative)
 * - Three traversal orders:
 *   1. Preorder: Root -> Left -> Right
 *   2. Inorder: Left -> Root -> Right (gives sorted order for BST)
 *   3. Postorder: Left -> Right -> Root (good for bottom-up operations)
 *
 * COMMON PATTERNS:
 * - Pass down info (current sum, current path)
 * - Return info up (subtree height, subtree sum)
 * - Combine left and right results
 *
 * TIME COMPLEXITY: O(n) - visit each node once
 * SPACE COMPLEXITY: O(h) - recursion stack, h = height
 */
public class Pattern8_TreeDFS {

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

    // ==================== EXAMPLE 1: Binary Tree Path Sum ====================
    /**
     * Problem: Check if there's a root-to-leaf path with given sum.
     * LeetCode #112 (Path Sum)
     *
     * Input: sum = 10
     *        1
     *       / \
     *      2   3
     *     / \
     *    4   5
     *
     * Output: true (path 1->2->5->2 would be 10, but 2 is not a leaf)
     *         false (no valid path)
     */
    public static boolean hasPathSum(TreeNode root, int sum) {
        if (root == null) {
            return false;
        }

        // If leaf node, check if remaining sum equals node value
        if (root.left == null && root.right == null) {
            return sum == root.val;
        }

        // Recursively check left and right subtrees with reduced sum
        return hasPathSum(root.left, sum - root.val) ||
               hasPathSum(root.right, sum - root.val);
    }

    // ==================== EXAMPLE 2: Find All Root-to-Leaf Paths ====================
    /**
     * Problem: Find all root-to-leaf paths with given sum.
     * LeetCode #113 (Path Sum II)
     *
     * Input: sum = 10
     * Output: All paths that sum to 10
     */
    public static List<List<Integer>> findAllPaths(TreeNode root, int sum) {
        List<List<Integer>> allPaths = new ArrayList<>();
        List<Integer> currentPath = new ArrayList<>();
        findPathsRecursive(root, sum, currentPath, allPaths);
        return allPaths;
    }

    /**
     * Helper: Recursive DFS to find all paths
     */
    private static void findPathsRecursive(TreeNode node, int sum,
                                           List<Integer> currentPath,
                                           List<List<Integer>> allPaths) {
        if (node == null) {
            return;
        }

        // Add current node to path
        currentPath.add(node.val);

        // If leaf node and sum matches, save path
        if (node.left == null && node.right == null && sum == node.val) {
            allPaths.add(new ArrayList<>(currentPath)); // Create copy
        } else {
            // Explore left and right subtrees
            findPathsRecursive(node.left, sum - node.val, currentPath, allPaths);
            findPathsRecursive(node.right, sum - node.val, currentPath, allPaths);
        }

        // Backtrack: remove current node from path
        currentPath.remove(currentPath.size() - 1);
    }

    // ==================== EXAMPLE 3: Sum of Path Numbers ====================
    /**
     * Problem: Sum all root-to-leaf path numbers.
     * LeetCode #129 (Sum Root to Leaf Numbers)
     *
     * Input:    1
     *          / \
     *         2   3
     *        /
     *       4
     *
     * Output: 124 + 13 = 137 (paths: 1->2->4 = 124, 1->3 = 13)
     */
    public static int sumNumbers(TreeNode root) {
        return sumNumbersHelper(root, 0);
    }

    private static int sumNumbersHelper(TreeNode node, int currentNumber) {
        if (node == null) {
            return 0;
        }

        // Build number by appending current digit
        currentNumber = currentNumber * 10 + node.val;

        // If leaf, return the number
        if (node.left == null && node.right == null) {
            return currentNumber;
        }

        // Sum of paths from left and right subtrees
        return sumNumbersHelper(node.left, currentNumber) +
               sumNumbersHelper(node.right, currentNumber);
    }

    // ==================== EXAMPLE 4: Path With Given Sequence ====================
    /**
     * Problem: Check if tree has root-to-leaf path matching sequence.
     *
     * Input: sequence = [1, 2, 4]
     * Output: true if path 1->2->4 exists
     */
    public static boolean findPath(TreeNode root, int[] sequence) {
        if (root == null) {
            return sequence.length == 0;
        }
        return findPathHelper(root, sequence, 0);
    }

    private static boolean findPathHelper(TreeNode node, int[] sequence, int index) {
        if (node == null) {
            return false;
        }

        // Check if index out of bounds or value doesn't match
        if (index >= sequence.length || node.val != sequence[index]) {
            return false;
        }

        // If leaf node, check if we've matched entire sequence
        if (node.left == null && node.right == null && index == sequence.length - 1) {
            return true;
        }

        // Check left and right subtrees
        return findPathHelper(node.left, sequence, index + 1) ||
               findPathHelper(node.right, sequence, index + 1);
    }

    // ==================== EXAMPLE 5: Count Paths for Sum ====================
    /**
     * Problem: Count all paths (not necessarily root-to-leaf) with given sum.
     * LeetCode #437 (Path Sum III)
     *
     * Input: sum = 8
     * Output: Count of paths that sum to 8 (can start/end anywhere)
     */
    public static int countPaths(TreeNode root, int sum) {
        List<Integer> currentPath = new ArrayList<>();
        return countPathsHelper(root, sum, currentPath);
    }

    private static int countPathsHelper(TreeNode node, int sum, List<Integer> currentPath) {
        if (node == null) {
            return 0;
        }

        // Add current node to path
        currentPath.add(node.val);

        // Count paths ending at current node
        int pathCount = 0;
        int pathSum = 0;

        // Check all possible paths ending at current node
        for (int i = currentPath.size() - 1; i >= 0; i--) {
            pathSum += currentPath.get(i);
            if (pathSum == sum) {
                pathCount++;
            }
        }

        // Add paths from left and right subtrees
        pathCount += countPathsHelper(node.left, sum, currentPath);
        pathCount += countPathsHelper(node.right, sum, currentPath);

        // Backtrack
        currentPath.remove(currentPath.size() - 1);

        return pathCount;
    }

    // ==================== EXAMPLE 6: Tree Diameter ====================
    /**
     * Problem: Find diameter of tree (longest path between any two nodes).
     * LeetCode #543 (Diameter of Binary Tree)
     *
     * APPROACH:
     * - For each node, diameter passing through it = left_height + right_height
     * - Track maximum diameter found
     */
    private static int treeDiameter = 0;

    public static int diameterOfBinaryTree(TreeNode root) {
        treeDiameter = 0;
        calculateHeight(root);
        return treeDiameter;
    }

    private static int calculateHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }

        // Get heights of left and right subtrees
        int leftHeight = calculateHeight(node.left);
        int rightHeight = calculateHeight(node.right);

        // Update diameter if path through current node is longer
        int diameter = leftHeight + rightHeight;
        treeDiameter = Math.max(treeDiameter, diameter);

        // Return height of current node's subtree
        return 1 + Math.max(leftHeight, rightHeight);
    }

    // ==================== EXAMPLE 7: Path with Maximum Sum ====================
    /**
     * Problem: Find maximum sum of any path in tree.
     * LeetCode #124 (Binary Tree Maximum Path Sum)
     *
     * Note: Path can start and end anywhere (not necessarily root-to-leaf)
     */
    private static int globalMaxSum = Integer.MIN_VALUE;

    public static int maxPathSum(TreeNode root) {
        globalMaxSum = Integer.MIN_VALUE;
        maxPathSumHelper(root);
        return globalMaxSum;
    }

    private static int maxPathSumHelper(TreeNode node) {
        if (node == null) {
            return 0;
        }

        // Get max sum from left and right (ignore negative sums)
        int leftSum = Math.max(maxPathSumHelper(node.left), 0);
        int rightSum = Math.max(maxPathSumHelper(node.right), 0);

        // Max sum path including current node
        int currentMaxSum = leftSum + rightSum + node.val;

        // Update global max
        globalMaxSum = Math.max(globalMaxSum, currentMaxSum);

        // Return max sum of single path through current node
        // (can only use one subtree when extending path upward)
        return node.val + Math.max(leftSum, rightSum);
    }

    // ==================== EXAMPLE 8: All Root-to-Leaf Paths ====================
    /**
     * Problem: Return all root-to-leaf paths.
     * LeetCode #257 (Binary Tree Paths)
     *
     * Input:    1
     *          / \
     *         2   3
     *        /
     *       5
     *
     * Output: ["1->2->5", "1->3"]
     */
    public static List<String> binaryTreePaths(TreeNode root) {
        List<String> paths = new ArrayList<>();
        if (root != null) {
            findPaths(root, "", paths);
        }
        return paths;
    }

    private static void findPaths(TreeNode node, String path, List<String> paths) {
        // Add current node to path
        path += node.val;

        // If leaf, add complete path
        if (node.left == null && node.right == null) {
            paths.add(path);
            return;
        }

        // Continue to children
        path += "->";
        if (node.left != null) {
            findPaths(node.left, path, paths);
        }
        if (node.right != null) {
            findPaths(node.right, path, paths);
        }
    }

    // ==================== EXAMPLE 9: Lowest Common Ancestor ====================
    /**
     * Problem: Find lowest common ancestor of two nodes.
     * LeetCode #236 (Lowest Common Ancestor of a Binary Tree)
     *
     * APPROACH:
     * - If current node is one of targets, return it
     * - Search left and right subtrees
     * - If both return non-null, current node is LCA
     * - Otherwise, return whichever is non-null
     */
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // Base case: reached null or found one of the nodes
        if (root == null || root == p || root == q) {
            return root;
        }

        // Search in left and right subtrees
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        // If both non-null, current node is LCA
        if (left != null && right != null) {
            return root;
        }

        // Return whichever is non-null (or null if both null)
        return left != null ? left : right;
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
        System.out.println("=== PATTERN 8: TREE DEPTH FIRST SEARCH ===\n");

        TreeNode root = createSampleTree();
        System.out.println("Sample Tree:");
        System.out.println("      1");
        System.out.println("    /   \\");
        System.out.println("   2     3");
        System.out.println("  / \\   / \\");
        System.out.println(" 4   5 6   7\n");

        // Test 1: Has Path Sum
        System.out.println("1. Has Path Sum (sum=8):");
        System.out.println("   Output: " + hasPathSum(root, 8));
        System.out.println("   Explanation: Path 1->2->5 = 8\n");

        // Test 2: Find All Paths
        System.out.println("2. Find All Paths (sum=8):");
        System.out.println("   Output: " + findAllPaths(root, 8) + "\n");

        // Test 3: Sum of Path Numbers
        System.out.println("3. Sum of Path Numbers:");
        System.out.println("   Output: " + sumNumbers(root));
        System.out.println("   Explanation: 124+125+136+137\n");

        // Test 4: Path With Sequence
        System.out.println("4. Path With Given Sequence [1,2,5]:");
        System.out.println("   Output: " + findPath(root, new int[]{1, 2, 5}) + "\n");

        // Test 5: Count Paths
        System.out.println("5. Count Paths with Sum=7:");
        System.out.println("   Output: " + countPaths(root, 7) + " paths\n");

        // Test 6: Tree Diameter
        System.out.println("6. Tree Diameter:");
        System.out.println("   Output: " + diameterOfBinaryTree(root));
        System.out.println("   Explanation: Longest path (e.g., 4->2->1->3->7)\n");

        // Test 7: Maximum Path Sum
        System.out.println("7. Maximum Path Sum:");
        System.out.println("   Output: " + maxPathSum(root) + "\n");

        // Test 8: All Root-to-Leaf Paths
        System.out.println("8. All Root-to-Leaf Paths:");
        System.out.println("   Output: " + binaryTreePaths(root) + "\n");

        // Test 9: Lowest Common Ancestor
        System.out.println("9. Lowest Common Ancestor of 4 and 5:");
        TreeNode lca = lowestCommonAncestor(root, root.left.left, root.left.right);
        System.out.println("   Output: " + (lca != null ? lca.val : "null"));
        System.out.println("   Explanation: LCA of 4 and 5 is 2");
    }
}
