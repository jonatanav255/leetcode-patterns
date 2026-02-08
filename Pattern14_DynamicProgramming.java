import java.util.*;

/**
 * PATTERN 14: DYNAMIC PROGRAMMING (DP)
 *
 * WHEN TO USE:
 * - Optimization problems (max/min, count ways)
 * - Overlapping subproblems (same calculation repeated)
 * - Optimal substructure (optimal solution uses optimal subsolutions)
 * - Keywords: "maximum", "minimum", "count ways", "longest", "shortest"
 *
 * HOW IT WORKS:
 * 1. Define state (what does dp[i] represent?)
 * 2. Find recurrence relation (how to compute dp[i] from smaller states?)
 * 3. Initialize base cases
 * 4. Determine iteration order
 * 5. Return final answer
 *
 * COMMON PATTERNS:
 * - 0/1 Knapsack
 * - Unbounded Knapsack
 * - Fibonacci-like
 * - Longest Common Subsequence (LCS)
 * - Longest Increasing Subsequence (LIS)
 * - Palindromes
 *
 * TIME COMPLEXITY: Usually O(n), O(n²), or O(n*m)
 * SPACE COMPLEXITY: Often optimizable from O(n) to O(1)
 */
public class Pattern14_DynamicProgramming {

    // ==================== EXAMPLE 1: Fibonacci ====================
    /**
     * Problem: Calculate nth Fibonacci number.
     * LeetCode #509 (Fibonacci Number)
     *
     * fib(n) = fib(n-1) + fib(n-2)
     */
    public static int fibonacci(int n) {
        if (n <= 1) return n;

        // dp[i] = ith Fibonacci number
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    /**
     * Space optimized: O(1)
     */
    public static int fibonacciOptimized(int n) {
        if (n <= 1) return n;

        int prev2 = 0; // fib(i-2)
        int prev1 = 1; // fib(i-1)

        for (int i = 2; i <= n; i++) {
            int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    // ==================== EXAMPLE 2: Climbing Stairs ====================
    /**
     * Problem: Count ways to climb n stairs (1 or 2 steps at a time).
     * LeetCode #70 (Climbing Stairs)
     *
     * Input: n = 3
     * Output: 3 (ways: 1+1+1, 1+2, 2+1)
     *
     * Recurrence: dp[i] = dp[i-1] + dp[i-2]
     */
    public static int climbStairs(int n) {
        if (n <= 2) return n;

        int[] dp = new int[n + 1];
        dp[1] = 1; // 1 way to reach step 1
        dp[2] = 2; // 2 ways to reach step 2

        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    // ==================== EXAMPLE 3: House Robber ====================
    /**
     * Problem: Rob houses to maximize money, can't rob adjacent houses.
     * LeetCode #198 (House Robber)
     *
     * Input: [2, 7, 9, 3, 1]
     * Output: 12 (rob house 0, 2, 4: 2+9+1=12)
     *
     * Recurrence: dp[i] = max(dp[i-1], dp[i-2] + nums[i])
     */
    public static int rob(int[] nums) {
        if (nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];

        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            // Either skip current house or rob it (and skip previous)
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }

        return dp[nums.length - 1];
    }

    // ==================== EXAMPLE 4: Coin Change ====================
    /**
     * Problem: Minimum coins needed to make amount (unbounded knapsack).
     * LeetCode #322 (Coin Change)
     *
     * Input: coins = [1, 2, 5], amount = 11
     * Output: 3 (5+5+1)
     *
     * Recurrence: dp[i] = min(dp[i], dp[i-coin] + 1)
     */
    public static int coinChange(int[] coins, int amount) {
        // dp[i] = min coins to make amount i
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1); // Initialize with impossible value
        dp[0] = 0; // 0 coins to make 0

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }

    // ==================== EXAMPLE 5: 0/1 Knapsack ====================
    /**
     * Problem: Maximum value with weight limit (can't repeat items).
     *
     * Input: weights = [1, 2, 3, 5], values = [1, 6, 10, 16], capacity = 7
     * Output: 22 (items 1, 2, 3: weight=2+3+5=10... wait, that's > 7)
     * Actually: 22 is items at indices 1 and 3: weight=2+5=7, value=6+16=22
     *
     * Recurrence:
     * dp[i][w] = max(dp[i-1][w], dp[i-1][w-weight[i]] + value[i])
     */
    public static int knapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;

        // dp[i][w] = max value using first i items with capacity w
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                // Option 1: Don't take item i
                dp[i][w] = dp[i - 1][w];

                // Option 2: Take item i (if it fits)
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        dp[i][w],
                        dp[i - 1][w - weights[i - 1]] + values[i - 1]
                    );
                }
            }
        }

        return dp[n][capacity];
    }

    // ==================== EXAMPLE 6: Longest Common Subsequence ====================
    /**
     * Problem: Find length of longest common subsequence.
     * LeetCode #1143 (Longest Common Subsequence)
     *
     * Input: s1 = "abcde", s2 = "ace"
     * Output: 3 ("ace" is LCS)
     *
     * Recurrence:
     * if s1[i] == s2[j]: dp[i][j] = dp[i-1][j-1] + 1
     * else: dp[i][j] = max(dp[i-1][j], dp[i][j-1])
     */
    public static int longestCommonSubsequence(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        // dp[i][j] = LCS length of s1[0..i-1] and s2[0..j-1]
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    // Characters match, extend LCS
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    // Take max of skipping from either string
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];
    }

    // ==================== EXAMPLE 7: Longest Increasing Subsequence ====================
    /**
     * Problem: Find length of longest increasing subsequence.
     * LeetCode #300 (Longest Increasing Subsequence)
     *
     * Input: [10, 9, 2, 5, 3, 7, 101, 18]
     * Output: 4 (LIS: [2, 3, 7, 101])
     *
     * Recurrence:
     * dp[i] = max(dp[j] + 1) for all j < i where nums[j] < nums[i]
     */
    public static int lengthOfLIS(int[] nums) {
        if (nums.length == 0) return 0;

        // dp[i] = length of LIS ending at index i
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1); // Each element is LIS of length 1

        int maxLength = 1;

        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLength = Math.max(maxLength, dp[i]);
        }

        return maxLength;
    }

    // ==================== EXAMPLE 8: Longest Palindromic Substring ====================
    /**
     * Problem: Find longest palindromic substring.
     * LeetCode #5 (Longest Palindromic Substring)
     *
     * Input: "babad"
     * Output: "bab" or "aba"
     *
     * Recurrence:
     * dp[i][j] = true if s[i..j] is palindrome
     * dp[i][j] = (s[i] == s[j]) && dp[i+1][j-1]
     */
    public static String longestPalindrome(String s) {
        if (s.length() < 2) return s;

        int n = s.length();
        // dp[i][j] = true if s[i..j] is palindrome
        boolean[][] dp = new boolean[n][n];

        int start = 0;
        int maxLength = 1;

        // All single characters are palindromes
        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }

        // Check for length 2
        for (int i = 0; i < n - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                dp[i][i + 1] = true;
                start = i;
                maxLength = 2;
            }
        }

        // Check for lengths > 2
        for (int len = 3; len <= n; len++) {
            for (int i = 0; i < n - len + 1; i++) {
                int j = i + len - 1;

                // Check if s[i..j] is palindrome
                if (s.charAt(i) == s.charAt(j) && dp[i + 1][j - 1]) {
                    dp[i][j] = true;
                    start = i;
                    maxLength = len;
                }
            }
        }

        return s.substring(start, start + maxLength);
    }

    // ==================== EXAMPLE 9: Word Break ====================
    /**
     * Problem: Check if string can be segmented into dictionary words.
     * LeetCode #139 (Word Break)
     *
     * Input: s = "leetcode", wordDict = ["leet", "code"]
     * Output: true ("leet" + "code")
     *
     * Recurrence:
     * dp[i] = true if s[0..i-1] can be segmented
     * dp[i] = dp[j] && dict.contains(s[j..i-1]) for some j < i
     */
    public static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int n = s.length();

        // dp[i] = true if s[0..i-1] can be segmented
        boolean[] dp = new boolean[n + 1];
        dp[0] = true; // Empty string

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                // If s[0..j-1] can be segmented and s[j..i-1] is in dict
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }

    // ==================== EXAMPLE 10: Unique Paths ====================
    /**
     * Problem: Count paths from top-left to bottom-right (only right/down).
     * LeetCode #62 (Unique Paths)
     *
     * Input: m = 3, n = 2
     * Output: 3 (right-down, down-right, down-right)
     *
     * Recurrence: dp[i][j] = dp[i-1][j] + dp[i][j-1]
     */
    public static int uniquePaths(int m, int n) {
        // dp[i][j] = paths to cell (i, j)
        int[][] dp = new int[m][n];

        // First row and column have only 1 path
        for (int i = 0; i < m; i++) dp[i][0] = 1;
        for (int j = 0; j < n; j++) dp[0][j] = 1;

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                // Paths from top + paths from left
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }

        return dp[m - 1][n - 1];
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 14: DYNAMIC PROGRAMMING ===\n");

        // Test 1: Fibonacci
        System.out.println("1. Fibonacci (n=10):");
        System.out.println("   Output: " + fibonacci(10) + "\n");

        // Test 2: Climbing Stairs
        System.out.println("2. Climbing Stairs (n=5):");
        System.out.println("   Output: " + climbStairs(5) + " ways\n");

        // Test 3: House Robber
        System.out.println("3. House Robber:");
        System.out.println("   Input: [2, 7, 9, 3, 1]");
        System.out.println("   Output: $" + rob(new int[]{2, 7, 9, 3, 1}) + "\n");

        // Test 4: Coin Change
        System.out.println("4. Coin Change:");
        System.out.println("   Coins: [1, 2, 5], Amount: 11");
        System.out.println("   Output: " + coinChange(new int[]{1, 2, 5}, 11) + " coins\n");

        // Test 5: 0/1 Knapsack
        System.out.println("5. 0/1 Knapsack:");
        int[] weights = {1, 2, 3, 5};
        int[] values = {1, 6, 10, 16};
        System.out.println("   Weights: " + Arrays.toString(weights));
        System.out.println("   Values: " + Arrays.toString(values));
        System.out.println("   Capacity: 7");
        System.out.println("   Max Value: " + knapsack(weights, values, 7) + "\n");

        // Test 6: Longest Common Subsequence
        System.out.println("6. Longest Common Subsequence:");
        System.out.println("   s1: \"abcde\", s2: \"ace\"");
        System.out.println("   Output: " + longestCommonSubsequence("abcde", "ace") + "\n");

        // Test 7: Longest Increasing Subsequence
        System.out.println("7. Longest Increasing Subsequence:");
        System.out.println("   Input: [10, 9, 2, 5, 3, 7, 101, 18]");
        System.out.println("   Output: " + lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}) + "\n");

        // Test 8: Longest Palindromic Substring
        System.out.println("8. Longest Palindromic Substring:");
        System.out.println("   Input: \"babad\"");
        System.out.println("   Output: \"" + longestPalindrome("babad") + "\"\n");

        // Test 9: Word Break
        System.out.println("9. Word Break:");
        System.out.println("   s: \"leetcode\", dict: [\"leet\", \"code\"]");
        System.out.println("   Output: " + wordBreak("leetcode", Arrays.asList("leet", "code")) + "\n");

        // Test 10: Unique Paths
        System.out.println("10. Unique Paths (3x2 grid):");
        System.out.println("    Output: " + uniquePaths(3, 2) + " paths");
    }
}
