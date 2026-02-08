import java.util.*;

/**
 * PATTERN 2: SLIDING WINDOW
 *
 * WHEN TO USE:
 * - Problems involving contiguous subarrays or substrings
 * - Need to find max/min/average of subarrays of size K
 * - Finding longest/shortest substring with certain properties
 * - Keywords: "contiguous", "subarray", "substring"
 *
 * HOW IT WORKS:
 * - Maintain a window over the array/string
 * - Two types:
 *   1. Fixed size window: Window size is constant
 *   2. Dynamic window: Window size changes based on conditions
 * - Slide window by adding next element and removing leftmost
 *
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1) for fixed, O(k) for dynamic with HashMap
 */
public class Pattern2_SlidingWindow {

    // ==================== EXAMPLE 1: Maximum Sum Subarray of Size K ====================
    /**
     * Problem: Find maximum sum of any contiguous subarray of size K.
     * LeetCode similar problems: #643
     *
     * Input: arr = [2, 1, 5, 1, 3, 2], k = 3
     * Output: 9 (subarray [5, 1, 3] has max sum)
     *
     * APPROACH: Fixed Size Sliding Window
     */
    public static int findMaxSumSubarray(int k, int[] arr) {
        int maxSum = 0;
        int windowSum = 0;
        int windowStart = 0;

        // Slide window across array
        for (int windowEnd = 0; windowEnd < arr.length; windowEnd++) {
            // Add next element to window
            windowSum += arr[windowEnd];

            // When window reaches size k
            if (windowEnd >= k - 1) {
                // Update max sum
                maxSum = Math.max(maxSum, windowSum);

                // Slide window: remove leftmost element
                windowSum -= arr[windowStart];
                windowStart++;
            }
        }

        return maxSum;
    }

    // ==================== EXAMPLE 2: Smallest Subarray with Sum >= S ====================
    /**
     * Problem: Find length of smallest contiguous subarray with sum >= S.
     * LeetCode #209 (Minimum Size Subarray Sum)
     *
     * Input: arr = [2, 1, 5, 2, 3, 2], S = 7
     * Output: 2 (subarray [5, 2] has sum = 7)
     *
     * APPROACH: Dynamic Sliding Window
     * - Expand window until sum >= S
     * - Shrink window while sum >= S to find minimum
     */
    public static int findMinSubarray(int S, int[] arr) {
        int minLength = Integer.MAX_VALUE;
        int windowSum = 0;
        int windowStart = 0;

        for (int windowEnd = 0; windowEnd < arr.length; windowEnd++) {
            // Expand window: add next element
            windowSum += arr[windowEnd];

            // Shrink window while sum >= S
            while (windowSum >= S) {
                // Update minimum length
                minLength = Math.min(minLength, windowEnd - windowStart + 1);

                // Remove leftmost element and shrink
                windowSum -= arr[windowStart];
                windowStart++;
            }
        }

        // Return 0 if no valid subarray found
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    // ==================== EXAMPLE 3: Longest Substring with K Distinct Characters ====================
    /**
     * Problem: Find length of longest substring with at most K distinct characters.
     * LeetCode #340 (Longest Substring with At Most K Distinct Characters)
     *
     * Input: str = "araaci", k = 2
     * Output: 4 (substring "araa" has 2 distinct chars)
     *
     * APPROACH: Dynamic window with HashMap to track character frequencies
     */
    public static int findLongestSubstringKDistinct(String str, int k) {
        if (str == null || str.length() == 0 || k == 0) return 0;

        int maxLength = 0;
        int windowStart = 0;
        // HashMap to store character frequencies in current window
        Map<Character, Integer> charFrequency = new HashMap<>();

        for (int windowEnd = 0; windowEnd < str.length(); windowEnd++) {
            // Expand window: add character to map
            char rightChar = str.charAt(windowEnd);
            charFrequency.put(rightChar, charFrequency.getOrDefault(rightChar, 0) + 1);

            // Shrink window if we have more than k distinct characters
            while (charFrequency.size() > k) {
                char leftChar = str.charAt(windowStart);
                charFrequency.put(leftChar, charFrequency.get(leftChar) - 1);

                // Remove character from map if frequency becomes 0
                if (charFrequency.get(leftChar) == 0) {
                    charFrequency.remove(leftChar);
                }
                windowStart++; // Shrink window
            }

            // Update max length (window has at most k distinct chars)
            maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
        }

        return maxLength;
    }

    // ==================== EXAMPLE 4: Fruits Into Baskets ====================
    /**
     * Problem: Pick maximum fruits from trees with at most 2 types.
     * LeetCode #904 (Fruit Into Baskets)
     *
     * Input: fruits = ['A', 'B', 'C', 'A', 'C']
     * Output: 3 (pick ['C', 'A', 'C'] - 2 types)
     *
     * PATTERN: Same as "longest substring with K=2 distinct characters"
     */
    public static int findMaxFruits(char[] fruits) {
        int maxFruits = 0;
        int windowStart = 0;
        Map<Character, Integer> fruitFrequency = new HashMap<>();

        for (int windowEnd = 0; windowEnd < fruits.length; windowEnd++) {
            // Add current fruit to basket
            char rightFruit = fruits[windowEnd];
            fruitFrequency.put(rightFruit, fruitFrequency.getOrDefault(rightFruit, 0) + 1);

            // If more than 2 types, shrink window
            while (fruitFrequency.size() > 2) {
                char leftFruit = fruits[windowStart];
                fruitFrequency.put(leftFruit, fruitFrequency.get(leftFruit) - 1);

                if (fruitFrequency.get(leftFruit) == 0) {
                    fruitFrequency.remove(leftFruit);
                }
                windowStart++;
            }

            // Update max fruits collected
            maxFruits = Math.max(maxFruits, windowEnd - windowStart + 1);
        }

        return maxFruits;
    }

    // ==================== EXAMPLE 5: Longest Substring Without Repeating Characters ====================
    /**
     * Problem: Find length of longest substring without repeating characters.
     * LeetCode #3 (Longest Substring Without Repeating Characters)
     *
     * Input: str = "abccde"
     * Output: 3 (substring "abc" or "cde")
     *
     * APPROACH: Use HashMap to store last seen index of each character
     */
    public static int findLongestSubstringNoRepeats(String str) {
        int maxLength = 0;
        int windowStart = 0;
        // Map: character -> last seen index
        Map<Character, Integer> charIndexMap = new HashMap<>();

        for (int windowEnd = 0; windowEnd < str.length(); windowEnd++) {
            char rightChar = str.charAt(windowEnd);

            // If character is already in window, shrink from left
            if (charIndexMap.containsKey(rightChar)) {
                // Move windowStart to position after last occurrence
                // But don't move it backwards!
                windowStart = Math.max(windowStart, charIndexMap.get(rightChar) + 1);
            }

            // Store/update current character's index
            charIndexMap.put(rightChar, windowEnd);

            // Update max length
            maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
        }

        return maxLength;
    }

    // ==================== EXAMPLE 6: Longest Repeating Character Replacement ====================
    /**
     * Problem: Find longest substring with same letter after replacing K characters.
     * LeetCode #424 (Longest Repeating Character Replacement)
     *
     * Input: str = "aabccbb", k = 2
     * Output: 5 (replace 2 'c's to get "aabbbbb", substring "bbbbb" = 5)
     *
     * KEY INSIGHT:
     * - If window has most frequent char with count 'maxFreq'
     * - And window size is 'windowSize'
     * - Then we need (windowSize - maxFreq) replacements
     * - If (windowSize - maxFreq) > k, window is invalid
     */
    public static int findLongestRepeatingReplacement(String str, int k) {
        int maxLength = 0;
        int windowStart = 0;
        int maxRepeatCount = 0; // Count of most frequent char in window
        Map<Character, Integer> charFrequency = new HashMap<>();

        for (int windowEnd = 0; windowEnd < str.length(); windowEnd++) {
            // Add character to window
            char rightChar = str.charAt(windowEnd);
            charFrequency.put(rightChar, charFrequency.getOrDefault(rightChar, 0) + 1);

            // Update max repeat count in current window
            maxRepeatCount = Math.max(maxRepeatCount, charFrequency.get(rightChar));

            // Current window size
            int windowSize = windowEnd - windowStart + 1;

            // If remaining characters > k, we can't make all same
            if (windowSize - maxRepeatCount > k) {
                // Shrink window from left
                char leftChar = str.charAt(windowStart);
                charFrequency.put(leftChar, charFrequency.get(leftChar) - 1);
                windowStart++;
            }

            // Update max length (window is valid now)
            maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
        }

        return maxLength;
    }

    // ==================== EXAMPLE 7: Permutation in String ====================
    /**
     * Problem: Check if string contains any permutation of a pattern.
     * LeetCode #567 (Permutation in String)
     *
     * Input: str = "oidbcaf", pattern = "abc"
     * Output: true (substring "bca" is permutation of "abc")
     *
     * APPROACH:
     * - Use fixed size window (size = pattern length)
     * - Track character frequencies
     * - When frequencies match, we found a permutation
     */
    public static boolean findPermutation(String str, String pattern) {
        int windowStart = 0;
        int matched = 0; // Count of characters matched
        Map<Character, Integer> charFrequency = new HashMap<>();

        // Store pattern character frequencies
        for (char c : pattern.toCharArray()) {
            charFrequency.put(c, charFrequency.getOrDefault(c, 0) + 1);
        }

        for (int windowEnd = 0; windowEnd < str.length(); windowEnd++) {
            char rightChar = str.charAt(windowEnd);

            // If character is in pattern, decrease its frequency
            if (charFrequency.containsKey(rightChar)) {
                charFrequency.put(rightChar, charFrequency.get(rightChar) - 1);
                // If frequency becomes 0, we matched this character completely
                if (charFrequency.get(rightChar) == 0) {
                    matched++;
                }
            }

            // If all characters matched, we found a permutation
            if (matched == charFrequency.size()) {
                return true;
            }

            // Shrink window when it reaches pattern size
            if (windowEnd >= pattern.length() - 1) {
                char leftChar = str.charAt(windowStart);

                // Remove leftmost character
                if (charFrequency.containsKey(leftChar)) {
                    if (charFrequency.get(leftChar) == 0) {
                        matched--; // This character was fully matched, now it's not
                    }
                    charFrequency.put(leftChar, charFrequency.get(leftChar) + 1);
                }
                windowStart++;
            }
        }

        return false;
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 2: SLIDING WINDOW ===\n");

        // Test 1: Maximum Sum Subarray
        System.out.println("1. Maximum Sum Subarray of Size K:");
        System.out.println("   Input: arr=[2, 1, 5, 1, 3, 2], k=3");
        System.out.println("   Output: " + findMaxSumSubarray(3, new int[]{2, 1, 5, 1, 3, 2}));
        System.out.println("   Explanation: [5, 1, 3] has max sum = 9\n");

        // Test 2: Smallest Subarray with Sum >= S
        System.out.println("2. Smallest Subarray with Sum >= S:");
        System.out.println("   Input: arr=[2, 1, 5, 2, 3, 2], S=7");
        System.out.println("   Output: " + findMinSubarray(7, new int[]{2, 1, 5, 2, 3, 2}));
        System.out.println("   Explanation: [5, 2] has sum=7, length=2\n");

        // Test 3: Longest Substring K Distinct
        System.out.println("3. Longest Substring with K Distinct Characters:");
        System.out.println("   Input: str=\"araaci\", k=2");
        System.out.println("   Output: " + findLongestSubstringKDistinct("araaci", 2));
        System.out.println("   Explanation: \"araa\" has 2 distinct chars, length=4\n");

        // Test 4: Fruits Into Baskets
        System.out.println("4. Fruits Into Baskets:");
        System.out.println("   Input: fruits=['A', 'B', 'C', 'A', 'C']");
        System.out.println("   Output: " + findMaxFruits(new char[]{'A', 'B', 'C', 'A', 'C'}));
        System.out.println("   Explanation: Pick ['C', 'A', 'C'], 2 types, count=3\n");

        // Test 5: No Repeating Characters
        System.out.println("5. Longest Substring Without Repeating Characters:");
        System.out.println("   Input: str=\"abccde\"");
        System.out.println("   Output: " + findLongestSubstringNoRepeats("abccde"));
        System.out.println("   Explanation: \"abc\" or \"cde\", length=3\n");

        // Test 6: Longest Repeating Replacement
        System.out.println("6. Longest Repeating Character Replacement:");
        System.out.println("   Input: str=\"aabccbb\", k=2");
        System.out.println("   Output: " + findLongestRepeatingReplacement("aabccbb", 2));
        System.out.println("   Explanation: Replace 2 c's -> \"aabbbbb\", length=5\n");

        // Test 7: Permutation in String
        System.out.println("7. Permutation in String:");
        System.out.println("   Input: str=\"oidbcaf\", pattern=\"abc\"");
        System.out.println("   Output: " + findPermutation("oidbcaf", "abc"));
        System.out.println("   Explanation: \"bca\" is permutation of \"abc\"");
    }
}
