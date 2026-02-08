import java.util.*;

/**
 * PATTERN 15: TOPOLOGICAL SORT (GRAPH)
 *
 * WHEN TO USE:
 * - Dependency resolution (tasks, courses, builds)
 * - Directed Acyclic Graph (DAG) ordering
 * - Find valid sequence respecting dependencies
 * - Keywords: "dependencies", "prerequisites", "order", "schedule"
 *
 * WHAT IS TOPOLOGICAL SORT:
 * - Linear ordering of vertices in DAG
 * - For every directed edge u -> v, u comes before v in ordering
 * - Only possible if graph has no cycles
 *
 * TWO APPROACHES:
 * 1. Kahn's Algorithm (BFS-based, using in-degrees)
 * 2. DFS-based (using recursion and stack)
 *
 * KAHN'S ALGORITHM:
 * 1. Calculate in-degree (incoming edges) for each vertex
 * 2. Add all vertices with in-degree 0 to queue (no dependencies)
 * 3. While queue not empty:
 *    - Remove vertex from queue
 *    - Add to result
 *    - Reduce in-degree of neighbors
 *    - If neighbor's in-degree becomes 0, add to queue
 * 4. If result size < vertices, cycle exists
 *
 * TIME COMPLEXITY: O(V + E) - vertices + edges
 * SPACE COMPLEXITY: O(V + E) for graph storage
 */
public class Pattern15_TopologicalSort {

    // ==================== EXAMPLE 1: Topological Sort (Basic) ====================
    /**
     * Problem: Find topological ordering of vertices.
     *
     * Input: vertices = 4, edges = [[3,2], [3,0], [2,0], [2,1]]
     * Output: [3, 2, 0, 1] or [3, 2, 1, 0]
     *
     * Graph:  3 -> 2 -> 0
     *              |
     *              v
     *              1
     */
    public static List<Integer> topologicalSort(int vertices, int[][] edges) {
        List<Integer> result = new ArrayList<>();

        // Build graph and calculate in-degrees
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        // Initialize
        for (int i = 0; i < vertices; i++) {
            graph.put(i, new ArrayList<>());
            inDegree.put(i, 0);
        }

        // Build graph
        for (int[] edge : edges) {
            int parent = edge[0];
            int child = edge[1];
            graph.get(parent).add(child);
            inDegree.put(child, inDegree.get(child) + 1);
        }

        // Find all sources (vertices with in-degree 0)
        Queue<Integer> sources = new LinkedList<>();
        for (Map.Entry<Integer, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                sources.offer(entry.getKey());
            }
        }

        // Process sources
        while (!sources.isEmpty()) {
            int vertex = sources.poll();
            result.add(vertex);

            // Reduce in-degree of children
            for (int child : graph.get(vertex)) {
                inDegree.put(child, inDegree.get(child) - 1);

                // If in-degree becomes 0, it's a new source
                if (inDegree.get(child) == 0) {
                    sources.offer(child);
                }
            }
        }

        // If result doesn't contain all vertices, cycle exists
        if (result.size() != vertices) {
            return new ArrayList<>(); // Cycle detected
        }

        return result;
    }

    // ==================== EXAMPLE 2: Course Schedule ====================
    /**
     * Problem: Check if all courses can be finished.
     * LeetCode #207 (Course Schedule)
     *
     * Input: numCourses = 2, prerequisites = [[1,0]]
     * Output: true (take course 0, then course 1)
     *
     * APPROACH: If topological sort includes all courses, possible
     */
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        // Build graph
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new ArrayList<>());
            inDegree.put(i, 0);
        }

        for (int[] prereq : prerequisites) {
            int course = prereq[0];
            int prerequisite = prereq[1];
            graph.get(prerequisite).add(course); // prerequisite -> course
            inDegree.put(course, inDegree.get(course) + 1);
        }

        // Topological sort
        Queue<Integer> sources = new LinkedList<>();
        for (Map.Entry<Integer, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                sources.offer(entry.getKey());
            }
        }

        int count = 0;
        while (!sources.isEmpty()) {
            int course = sources.poll();
            count++;

            for (int next : graph.get(course)) {
                inDegree.put(next, inDegree.get(next) - 1);
                if (inDegree.get(next) == 0) {
                    sources.offer(next);
                }
            }
        }

        // Can finish if no cycle (all courses processed)
        return count == numCourses;
    }

    // ==================== EXAMPLE 3: Course Schedule II ====================
    /**
     * Problem: Return course order to finish all courses.
     * LeetCode #210 (Course Schedule II)
     *
     * Input: numCourses = 4, prerequisites = [[1,0], [2,0], [3,1], [3,2]]
     * Output: [0, 1, 2, 3] or [0, 2, 1, 3]
     */
    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        // Build graph
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new ArrayList<>());
            inDegree.put(i, 0);
        }

        for (int[] prereq : prerequisites) {
            int course = prereq[0];
            int prerequisite = prereq[1];
            graph.get(prerequisite).add(course);
            inDegree.put(course, inDegree.get(course) + 1);
        }

        // Topological sort
        Queue<Integer> sources = new LinkedList<>();
        for (Map.Entry<Integer, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                sources.offer(entry.getKey());
            }
        }

        int[] result = new int[numCourses];
        int index = 0;

        while (!sources.isEmpty()) {
            int course = sources.poll();
            result[index++] = course;

            for (int next : graph.get(course)) {
                inDegree.put(next, inDegree.get(next) - 1);
                if (inDegree.get(next) == 0) {
                    sources.offer(next);
                }
            }
        }

        // If not all courses processed, cycle exists
        if (index != numCourses) {
            return new int[0];
        }

        return result;
    }

    // ==================== EXAMPLE 4: All Tasks Scheduling Orders ====================
    /**
     * Problem: Find all possible topological orderings.
     *
     * Input: tasks = 3, prerequisites = [[0,1], [1,2]]
     * Output: [[0,1,2]] (only one valid order)
     */
    public static List<List<Integer>> allSchedulingOrders(int tasks, int[][] prerequisites) {
        List<List<Integer>> result = new ArrayList<>();

        // Build graph
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int i = 0; i < tasks; i++) {
            graph.put(i, new ArrayList<>());
            inDegree.put(i, 0);
        }

        for (int[] prereq : prerequisites) {
            int parent = prereq[0];
            int child = prereq[1];
            graph.get(parent).add(child);
            inDegree.put(child, inDegree.get(child) + 1);
        }

        // Find all orderings using backtracking
        List<Integer> current = new ArrayList<>();
        findAllOrderings(graph, inDegree, current, result);

        return result;
    }

    /**
     * Helper: Backtracking to find all orderings
     */
    private static void findAllOrderings(Map<Integer, List<Integer>> graph,
                                          Map<Integer, Integer> inDegree,
                                          List<Integer> current,
                                          List<List<Integer>> result) {
        // Find all sources (tasks with in-degree 0)
        List<Integer> sources = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                sources.add(entry.getKey());
            }
        }

        // If no sources left
        if (sources.isEmpty()) {
            // If we've scheduled all tasks, add to result
            if (current.size() == inDegree.size()) {
                result.add(new ArrayList<>(current));
            }
            return;
        }

        // Try each source
        for (int source : sources) {
            // Add source to current ordering
            current.add(source);

            // Remove source (mark as infinite to "remove" it)
            inDegree.put(source, Integer.MAX_VALUE);

            // Reduce in-degree of children
            for (int child : graph.get(source)) {
                inDegree.put(child, inDegree.get(child) - 1);
            }

            // Recurse
            findAllOrderings(graph, inDegree, current, result);

            // Backtrack
            current.remove(current.size() - 1);
            inDegree.put(source, 0);
            for (int child : graph.get(source)) {
                inDegree.put(child, inDegree.get(child) + 1);
            }
        }
    }

    // ==================== EXAMPLE 5: Alien Dictionary ====================
    /**
     * Problem: Find order of characters in alien language.
     * LeetCode #269 (Alien Dictionary)
     *
     * Input: words = ["wrt", "wrf", "er", "ett", "rftt"]
     * Output: "wertf"
     *
     * APPROACH:
     * - Compare adjacent words to find character order
     * - Build graph of character dependencies
     * - Topological sort on characters
     */
    public static String alienOrder(String[] words) {
        // Build graph
        Map<Character, List<Character>> graph = new HashMap<>();
        Map<Character, Integer> inDegree = new HashMap<>();

        // Initialize with all characters
        for (String word : words) {
            for (char c : word.toCharArray()) {
                graph.putIfAbsent(c, new ArrayList<>());
                inDegree.putIfAbsent(c, 0);
            }
        }

        // Build edges by comparing adjacent words
        for (int i = 0; i < words.length - 1; i++) {
            String word1 = words[i];
            String word2 = words[i + 1];

            // Find first different character
            int minLength = Math.min(word1.length(), word2.length());
            for (int j = 0; j < minLength; j++) {
                char c1 = word1.charAt(j);
                char c2 = word2.charAt(j);

                if (c1 != c2) {
                    // c1 comes before c2
                    graph.get(c1).add(c2);
                    inDegree.put(c2, inDegree.get(c2) + 1);
                    break; // Only first difference matters
                }
            }
        }

        // Topological sort
        Queue<Character> sources = new LinkedList<>();
        for (Map.Entry<Character, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                sources.offer(entry.getKey());
            }
        }

        StringBuilder result = new StringBuilder();

        while (!sources.isEmpty()) {
            char c = sources.poll();
            result.append(c);

            for (char next : graph.get(c)) {
                inDegree.put(next, inDegree.get(next) - 1);
                if (inDegree.get(next) == 0) {
                    sources.offer(next);
                }
            }
        }

        // If not all characters processed, cycle or invalid
        if (result.length() != inDegree.size()) {
            return "";
        }

        return result.toString();
    }

    // ==================== EXAMPLE 6: Sequence Reconstruction ====================
    /**
     * Problem: Check if sequence is uniquely reconstructible from subsequences.
     * LeetCode #444 (Sequence Reconstruction)
     *
     * Input: org = [1,2,3], seqs = [[1,2], [1,3]]
     * Output: false (could be [1,2,3] or [1,3,2])
     */
    public static boolean sequenceReconstruction(int[] org, List<List<Integer>> seqs) {
        // Build graph from sequences
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        // Initialize
        for (int num : org) {
            graph.put(num, new ArrayList<>());
            inDegree.put(num, 0);
        }

        // Build edges
        for (List<Integer> seq : seqs) {
            for (int i = 0; i < seq.size() - 1; i++) {
                int from = seq.get(i);
                int to = seq.get(i + 1);

                graph.get(from).add(to);
                inDegree.put(to, inDegree.get(to) + 1);
            }
        }

        // Topological sort - must have unique ordering
        Queue<Integer> sources = new LinkedList<>();
        for (Map.Entry<Integer, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                sources.offer(entry.getKey());
            }
        }

        int index = 0;
        while (!sources.isEmpty()) {
            // For unique reconstruction, only 1 source at a time
            if (sources.size() > 1) {
                return false;
            }

            int num = sources.poll();

            // Check if matches original sequence
            if (org[index++] != num) {
                return false;
            }

            for (int next : graph.get(num)) {
                inDegree.put(next, inDegree.get(next) - 1);
                if (inDegree.get(next) == 0) {
                    sources.offer(next);
                }
            }
        }

        return index == org.length;
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 15: TOPOLOGICAL SORT (GRAPH) ===\n");

        // Test 1: Basic Topological Sort
        System.out.println("1. Topological Sort:");
        int[][] edges1 = {{3, 2}, {3, 0}, {2, 0}, {2, 1}};
        System.out.println("   Vertices: 4, Edges: [[3,2], [3,0], [2,0], [2,1]]");
        System.out.println("   Output: " + topologicalSort(4, edges1) + "\n");

        // Test 2: Course Schedule
        System.out.println("2. Course Schedule:");
        int[][] prereq2 = {{1, 0}};
        System.out.println("   numCourses: 2, prerequisites: [[1,0]]");
        System.out.println("   Can Finish: " + canFinish(2, prereq2) + "\n");

        // Test 3: Course Schedule II
        System.out.println("3. Course Schedule II:");
        int[][] prereq3 = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        System.out.println("   numCourses: 4, prerequisites: [[1,0], [2,0], [3,1], [3,2]]");
        System.out.println("   Order: " + Arrays.toString(findOrder(4, prereq3)) + "\n");

        // Test 4: All Scheduling Orders
        System.out.println("4. All Tasks Scheduling Orders:");
        int[][] prereq4 = {{0, 1}, {1, 2}};
        System.out.println("   Tasks: 3, prerequisites: [[0,1], [1,2]]");
        System.out.println("   All Orders: " + allSchedulingOrders(3, prereq4) + "\n");

        // Test 5: Alien Dictionary
        System.out.println("5. Alien Dictionary:");
        String[] words5 = {"wrt", "wrf", "er", "ett", "rftt"};
        System.out.println("   Words: [\"wrt\", \"wrf\", \"er\", \"ett\", \"rftt\"]");
        System.out.println("   Character Order: \"" + alienOrder(words5) + "\"\n");

        // Test 6: Sequence Reconstruction
        System.out.println("6. Sequence Reconstruction:");
        int[] org = {1, 2, 3};
        List<List<Integer>> seqs = Arrays.asList(
            Arrays.asList(1, 2),
            Arrays.asList(1, 3)
        );
        System.out.println("   Original: [1, 2, 3]");
        System.out.println("   Sequences: [[1,2], [1,3]]");
        System.out.println("   Unique: " + sequenceReconstruction(org, seqs));
    }
}
