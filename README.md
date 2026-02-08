# LeetCode Patterns - Java Guide

This repository contains comprehensive examples of all major LeetCode patterns with detailed Java implementations and comments.

## 📚 Pattern List

### **Pattern 1: Two Pointers**
- Used for: Array/String problems with sorted data or finding pairs
- Time: O(n), Space: O(1)
- Examples: Pair with target sum, Remove duplicates, Squaring sorted array

### **Pattern 2: Sliding Window**
- Used for: Contiguous subarrays/substrings problems
- Time: O(n), Space: O(1) or O(k)
- Examples: Maximum sum subarray, Longest substring with K distinct characters

### **Pattern 3: Fast & Slow Pointers**
- Used for: LinkedList cycle detection, middle element finding
- Time: O(n), Space: O(1)
- Examples: LinkedList cycle, Happy number, Middle of LinkedList

### **Pattern 4: Merge Intervals**
- Used for: Overlapping intervals problems
- Time: O(n log n), Space: O(n)
- Examples: Merge intervals, Insert interval, Meeting rooms

### **Pattern 5: Cyclic Sort**
- Used for: Problems with arrays containing numbers in a given range
- Time: O(n), Space: O(1)
- Examples: Find missing number, Find all duplicates

### **Pattern 6: In-place Reversal of LinkedList**
- Used for: LinkedList manipulation without extra space
- Time: O(n), Space: O(1)
- Examples: Reverse LinkedList, Reverse sublist, Reverse every K-element

### **Pattern 7: Tree Breadth First Search (BFS)**
- Used for: Level-order tree traversal
- Time: O(n), Space: O(n)
- Examples: Level order traversal, Zigzag traversal, Minimum depth

### **Pattern 8: Tree Depth First Search (DFS)**
- Used for: Tree path problems, recursion
- Time: O(n), Space: O(h) where h is height
- Examples: Path sum, All paths, Diameter of tree

### **Pattern 9: Two Heaps**
- Used for: Finding median or managing two sets of data
- Time: O(log n) for insert, Space: O(n)
- Examples: Find median from data stream, Sliding window median

### **Pattern 10: Subsets (Backtracking)**
- Used for: Permutations, combinations, subsets
- Time: O(2^n) for subsets, O(n!) for permutations
- Examples: Subsets, Permutations, Combinations

### **Pattern 11: Modified Binary Search**
- Used for: Sorted arrays with a twist
- Time: O(log n), Space: O(1)
- Examples: Order-agnostic search, Search in rotated array, Find range

### **Pattern 12: Top K Elements**
- Used for: Finding K largest/smallest elements
- Time: O(n log k), Space: O(k)
- Examples: Top K frequent elements, Kth largest element

### **Pattern 13: K-way Merge**
- Used for: Merging K sorted arrays/lists
- Time: O(N log k), Space: O(k)
- Examples: Merge K sorted lists, Kth smallest in sorted matrix

### **Pattern 14: Dynamic Programming**
- Used for: Optimization problems with overlapping subproblems
- Time: Varies, Space: O(n) or O(n²)
- Examples: Fibonacci, Knapsack, Longest common subsequence

### **Pattern 15: Topological Sort (Graph)**
- Used for: Dependency resolution, task scheduling
- Time: O(V + E), Space: O(V + E)
- Examples: Course schedule, Task scheduling, Alien dictionary

## 🚀 How to Use This Repository

1. Each pattern has its own Java file with multiple examples
2. Every example includes:
   - Problem description
   - Detailed comments explaining the approach
   - Time and space complexity analysis
   - Step-by-step code walkthrough
3. Run any file to see example outputs

## 📖 Learning Path

1. Start with **Two Pointers** and **Sliding Window** (easiest)
2. Move to **Binary Search** and **Fast & Slow Pointers**
3. Learn **Tree DFS/BFS** patterns
4. Master **Backtracking** and **Dynamic Programming**
5. Advanced: **Graph algorithms** and **Heaps**

## 🎯 Pattern Recognition Tips

- **Two Pointers**: Sorted array + find pairs/triplets
- **Sliding Window**: Subarray/substring + contiguous
- **Binary Search**: Sorted + search in O(log n)
- **BFS**: Level-by-level traversal, shortest path
- **DFS**: Explore all paths, backtracking
- **DP**: "Maximum/minimum", "count ways", overlapping subproblems
- **Greedy**: Local optimal choices
- **Backtracking**: Generate all combinations/permutations

Happy Coding! 🎉
