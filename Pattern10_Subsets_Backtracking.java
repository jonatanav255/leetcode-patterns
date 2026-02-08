import java.util.*;

/**
 * PATTERN 10: SUBSETS (BACKTRACKING)
 *
 * WHEN TO USE:
 * - Generate all combinations, permutations, or subsets
 * - Explore all possible solutions
 * - Keywords: "all possible", "generate all", "combinations", "permutations"
 *
 * HOW IT WORKS:
 * - Build solution incrementally
 * - At each step, make a choice
 * - Recursively explore that choice
 * - Backtrack (undo choice) and try next option
 *
 * TEMPLATE:
 * void backtrack(choices, currentSolution, allSolutions) {
 *     if (isComplete(currentSolution)) {
 *         allSolutions.add(copy of currentSolution)
 *         return
 *     }
 *     for each choice in choices {
 *         make choice
 *         backtrack(remaining, currentSolution, allSolutions)
 *         undo choice (backtrack)
 *     }
 * }
 *
 * TIME COMPLEXITY: Varies by problem
 * - Subsets: O(2^n) - each element can be in or out
 * - Permutations: O(n! * n) - n! permutations, n to copy each
 * SPACE COMPLEXITY: O(n) for recursion depth
 */
public class Pattern10_Subsets_Backtracking {

    // ==================== EXAMPLE 1: Subsets ====================
    /**
     * Problem: Generate all subsets of a set.
     * LeetCode #78 (Subsets)
     *
     * Input: [1, 2, 3]
     * Output: [[], [1], [2], [3], [1,2], [1,3], [2,3], [1,2,3]]
     *
     * APPROACH 1: Backtracking (Recursion)
     */
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        subsetsHelper(nums, 0, current, result);
        return result;
    }

    private static void subsetsHelper(int[] nums, int index,
                                       List<Integer> current,
                                       List<List<Integer>> result) {
        // Add current subset to result
        result.add(new ArrayList<>(current));

        // Try adding each remaining element
        for (int i = index; i < nums.length; i++) {
            // Make choice: include nums[i]
            current.add(nums[i]);

            // Recurse with next index
            subsetsHelper(nums, i + 1, current, result);

            // Backtrack: remove nums[i]
            current.remove(current.size() - 1);
        }
    }

    /**
     * APPROACH 2: Iterative (BFS-like)
     */
    public static List<List<Integer>> subsetsIterative(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>()); // Start with empty set

        // For each number, add it to all existing subsets
        for (int num : nums) {
            int size = result.size();
            for (int i = 0; i < size; i++) {
                // Create new subset by adding num to existing subset
                List<Integer> newSubset = new ArrayList<>(result.get(i));
                newSubset.add(num);
                result.add(newSubset);
            }
        }

        return result;
    }

    // ==================== EXAMPLE 2: Subsets with Duplicates ====================
    /**
     * Problem: Generate all unique subsets when array has duplicates.
     * LeetCode #90 (Subsets II)
     *
     * Input: [1, 2, 2]
     * Output: [[], [1], [2], [1,2], [2,2], [1,2,2]]
     *
     * APPROACH: Sort first, skip duplicates at same level
     */
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums); // Sort to group duplicates
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        subsetsWithDupHelper(nums, 0, current, result);
        return result;
    }

    private static void subsetsWithDupHelper(int[] nums, int index,
                                              List<Integer> current,
                                              List<List<Integer>> result) {
        result.add(new ArrayList<>(current));

        for (int i = index; i < nums.length; i++) {
            // Skip duplicates at the same level
            if (i > index && nums[i] == nums[i - 1]) {
                continue;
            }

            current.add(nums[i]);
            subsetsWithDupHelper(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }

    // ==================== EXAMPLE 3: Permutations ====================
    /**
     * Problem: Generate all permutations of array.
     * LeetCode #46 (Permutations)
     *
     * Input: [1, 2, 3]
     * Output: [[1,2,3], [1,3,2], [2,1,3], [2,3,1], [3,1,2], [3,2,1]]
     */
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        permuteHelper(nums, current, used, result);
        return result;
    }

    private static void permuteHelper(int[] nums, List<Integer> current,
                                       boolean[] used,
                                       List<List<Integer>> result) {
        // If permutation complete, add to result
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Try each number
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue; // Skip if already used

            // Make choice
            current.add(nums[i]);
            used[i] = true;

            // Recurse
            permuteHelper(nums, current, used, result);

            // Backtrack
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    // ==================== EXAMPLE 4: Permutations with Duplicates ====================
    /**
     * Problem: Generate unique permutations when array has duplicates.
     * LeetCode #47 (Permutations II)
     *
     * Input: [1, 1, 2]
     * Output: [[1,1,2], [1,2,1], [2,1,1]]
     */
    public static List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums); // Sort to handle duplicates
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        permuteUniqueHelper(nums, current, used, result);
        return result;
    }

    private static void permuteUniqueHelper(int[] nums, List<Integer> current,
                                             boolean[] used,
                                             List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;

            // Skip duplicates: if current same as previous and previous not used
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }

            current.add(nums[i]);
            used[i] = true;

            permuteUniqueHelper(nums, current, used, result);

            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    // ==================== EXAMPLE 5: Combinations ====================
    /**
     * Problem: Generate all combinations of k numbers from 1 to n.
     * LeetCode #77 (Combinations)
     *
     * Input: n=4, k=2
     * Output: [[1,2], [1,3], [1,4], [2,3], [2,4], [3,4]]
     */
    public static List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        combineHelper(1, n, k, current, result);
        return result;
    }

    private static void combineHelper(int start, int n, int k,
                                       List<Integer> current,
                                       List<List<Integer>> result) {
        // If combination is complete
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Optimization: if not enough numbers remaining, stop
        int needed = k - current.size();
        int available = n - start + 1;
        if (available < needed) return;

        // Try each number from start to n
        for (int i = start; i <= n; i++) {
            current.add(i);
            combineHelper(i + 1, n, k, current, result);
            current.remove(current.size() - 1);
        }
    }

    // ==================== EXAMPLE 6: Combination Sum ====================
    /**
     * Problem: Find all combinations that sum to target (can reuse elements).
     * LeetCode #39 (Combination Sum)
     *
     * Input: candidates = [2, 3, 6, 7], target = 7
     * Output: [[2,2,3], [7]]
     */
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        Arrays.sort(candidates); // Sort for optimization
        combinationSumHelper(candidates, target, 0, current, result);
        return result;
    }

    private static void combinationSumHelper(int[] candidates, int target,
                                              int start, List<Integer> current,
                                              List<List<Integer>> result) {
        // If target reached, add combination
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        // If target negative, stop
        if (target < 0) return;

        // Try each candidate
        for (int i = start; i < candidates.length; i++) {
            // Optimization: if current > target, all remaining will be too
            if (candidates[i] > target) break;

            current.add(candidates[i]);
            // Can reuse same element, so pass 'i' not 'i+1'
            combinationSumHelper(candidates, target - candidates[i], i, current, result);
            current.remove(current.size() - 1);
        }
    }

    // ==================== EXAMPLE 7: Palindrome Partitioning ====================
    /**
     * Problem: Partition string into all possible palindrome substrings.
     * LeetCode #131 (Palindrome Partitioning)
     *
     * Input: "aab"
     * Output: [["a","a","b"], ["aa","b"]]
     */
    public static List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> current = new ArrayList<>();
        partitionHelper(s, 0, current, result);
        return result;
    }

    private static void partitionHelper(String s, int start,
                                         List<String> current,
                                         List<List<String>> result) {
        // If reached end, add partition
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Try all possible cuts
        for (int end = start + 1; end <= s.length(); end++) {
            String substring = s.substring(start, end);

            // If substring is palindrome, explore further
            if (isPalindrome(substring)) {
                current.add(substring);
                partitionHelper(s, end, current, result);
                current.remove(current.size() - 1);
            }
        }
    }

    private static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    // ==================== EXAMPLE 8: Letter Case Permutation ====================
    /**
     * Problem: Generate all permutations by changing letter cases.
     * LeetCode #784 (Letter Case Permutation)
     *
     * Input: "a1b2"
     * Output: ["a1b2", "a1B2", "A1b2", "A1B2"]
     */
    public static List<String> letterCasePermutation(String s) {
        List<String> result = new ArrayList<>();
        letterCaseHelper(s.toCharArray(), 0, result);
        return result;
    }

    private static void letterCaseHelper(char[] chars, int index, List<String> result) {
        // If processed all characters, add to result
        if (index == chars.length) {
            result.add(new String(chars));
            return;
        }

        // Process current character
        char c = chars[index];

        if (Character.isLetter(c)) {
            // Try lowercase
            chars[index] = Character.toLowerCase(c);
            letterCaseHelper(chars, index + 1, result);

            // Try uppercase
            chars[index] = Character.toUpperCase(c);
            letterCaseHelper(chars, index + 1, result);
        } else {
            // Digit, just move forward
            letterCaseHelper(chars, index + 1, result);
        }
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 10: SUBSETS (BACKTRACKING) ===\n");

        // Test 1: Subsets
        System.out.println("1. Subsets:");
        System.out.println("   Input: [1, 2, 3]");
        System.out.println("   Output: " + subsets(new int[]{1, 2, 3}) + "\n");

        // Test 2: Subsets with Duplicates
        System.out.println("2. Subsets with Duplicates:");
        System.out.println("   Input: [1, 2, 2]");
        System.out.println("   Output: " + subsetsWithDup(new int[]{1, 2, 2}) + "\n");

        // Test 3: Permutations
        System.out.println("3. Permutations:");
        System.out.println("   Input: [1, 2, 3]");
        System.out.println("   Output: " + permute(new int[]{1, 2, 3}) + "\n");

        // Test 4: Permutations with Duplicates
        System.out.println("4. Permutations with Duplicates:");
        System.out.println("   Input: [1, 1, 2]");
        System.out.println("   Output: " + permuteUnique(new int[]{1, 1, 2}) + "\n");

        // Test 5: Combinations
        System.out.println("5. Combinations (n=4, k=2):");
        System.out.println("   Output: " + combine(4, 2) + "\n");

        // Test 6: Combination Sum
        System.out.println("6. Combination Sum:");
        System.out.println("   Input: [2, 3, 6, 7], target=7");
        System.out.println("   Output: " + combinationSum(new int[]{2, 3, 6, 7}, 7) + "\n");

        // Test 7: Palindrome Partitioning
        System.out.println("7. Palindrome Partitioning:");
        System.out.println("   Input: \"aab\"");
        System.out.println("   Output: " + partition("aab") + "\n");

        // Test 8: Letter Case Permutation
        System.out.println("8. Letter Case Permutation:");
        System.out.println("   Input: \"a1b2\"");
        System.out.println("   Output: " + letterCasePermutation("a1b2"));
    }
}
