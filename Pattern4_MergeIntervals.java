import java.util.*;

/**
 * PATTERN 4: MERGE INTERVALS
 *
 * WHEN TO USE:
 * - Problems involving overlapping intervals
 * - Merging/inserting intervals
 * - Finding conflicts in schedules (meeting rooms)
 * - Keywords: "intervals", "merge", "overlap", "schedule"
 *
 * HOW IT WORKS:
 * 1. Sort intervals by start time
 * 2. Iterate through sorted intervals
 * 3. Check if current interval overlaps with previous
 * 4. Merge if overlap, otherwise add as new interval
 *
 * OVERLAP CONDITION:
 * - Two intervals [a, b] and [c, d] overlap if: a <= d && c <= b
 * - Simplified (if sorted by start): b >= c
 *
 * TIME COMPLEXITY: O(n log n) for sorting
 * SPACE COMPLEXITY: O(n) for result
 */
public class Pattern4_MergeIntervals {

    // ==================== Interval Class Definition ====================
    static class Interval {
        int start;
        int end;

        Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }

        @Override
        public String toString() {
            return "[" + start + ", " + end + "]";
        }
    }

    // ==================== EXAMPLE 1: Merge Intervals ====================
    /**
     * Problem: Merge all overlapping intervals.
     * LeetCode #56 (Merge Intervals)
     *
     * Input: [[1,4], [2,5], [7,9]]
     * Output: [[1,5], [7,9]]
     * Explanation: [1,4] and [2,5] overlap -> merge to [1,5]
     */
    public static List<Interval> merge(List<Interval> intervals) {
        if (intervals.size() < 2) {
            return intervals;
        }

        // Step 1: Sort by start time
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        List<Interval> mergedIntervals = new ArrayList<>();

        // Start with first interval
        Interval current = intervals.get(0);
        int currentStart = current.start;
        int currentEnd = current.end;

        // Step 2: Iterate through sorted intervals
        for (int i = 1; i < intervals.size(); i++) {
            Interval next = intervals.get(i);

            // Check if overlap: current.end >= next.start
            if (currentEnd >= next.start) {
                // Overlap! Merge by extending end to maximum
                currentEnd = Math.max(currentEnd, next.end);
            } else {
                // No overlap, add current interval to result
                mergedIntervals.add(new Interval(currentStart, currentEnd));

                // Start new interval
                currentStart = next.start;
                currentEnd = next.end;
            }
        }

        // Don't forget to add last interval
        mergedIntervals.add(new Interval(currentStart, currentEnd));

        return mergedIntervals;
    }

    // ==================== EXAMPLE 2: Insert Interval ====================
    /**
     * Problem: Insert new interval and merge if necessary.
     * LeetCode #57 (Insert Interval)
     *
     * Input: intervals = [[1,3], [6,9]], newInterval = [2,5]
     * Output: [[1,5], [6,9]]
     */
    public static List<Interval> insert(List<Interval> intervals, Interval newInterval) {
        List<Interval> result = new ArrayList<>();
        int i = 0;

        // Part 1: Add all intervals that come BEFORE newInterval (no overlap)
        while (i < intervals.size() && intervals.get(i).end < newInterval.start) {
            result.add(intervals.get(i));
            i++;
        }

        // Part 2: Merge all overlapping intervals with newInterval
        while (i < intervals.size() && intervals.get(i).start <= newInterval.end) {
            // Expand newInterval to include overlapping interval
            newInterval.start = Math.min(newInterval.start, intervals.get(i).start);
            newInterval.end = Math.max(newInterval.end, intervals.get(i).end);
            i++;
        }
        result.add(newInterval); // Add merged interval

        // Part 3: Add remaining intervals that come AFTER newInterval
        while (i < intervals.size()) {
            result.add(intervals.get(i));
            i++;
        }

        return result;
    }

    // ==================== EXAMPLE 3: Intervals Intersection ====================
    /**
     * Problem: Find intersection of two interval lists.
     * LeetCode #986 (Interval List Intersections)
     *
     * Input: arr1 = [[1,3], [5,6], [7,9]]
     *        arr2 = [[2,3], [5,7]]
     * Output: [[2,3], [5,6], [7,7]]
     */
    public static List<Interval> intersect(Interval[] arr1, Interval[] arr2) {
        List<Interval> result = new ArrayList<>();
        int i = 0, j = 0;

        // Use two pointers to traverse both arrays
        while (i < arr1.length && j < arr2.length) {
            // Check if intervals overlap
            // They overlap if: start of one <= end of other (for both)
            boolean overlaps = arr1[i].start <= arr2[j].end && arr2[j].start <= arr1[i].end;

            if (overlaps) {
                // Find intersection
                int start = Math.max(arr1[i].start, arr2[j].start);
                int end = Math.min(arr1[i].end, arr2[j].end);
                result.add(new Interval(start, end));
            }

            // Move pointer of interval that ends first
            if (arr1[i].end < arr2[j].end) {
                i++;
            } else {
                j++;
            }
        }

        return result;
    }

    // ==================== EXAMPLE 4: Conflicting Appointments ====================
    /**
     * Problem: Check if person can attend all appointments (no overlap).
     * LeetCode #252 (Meeting Rooms)
     *
     * Input: [[1,4], [2,5], [7,9]]
     * Output: false (first two appointments overlap)
     */
    public static boolean canAttendAllAppointments(Interval[] intervals) {
        // Sort by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));

        // Check if any two consecutive intervals overlap
        for (int i = 1; i < intervals.length; i++) {
            // If previous end > current start, they overlap
            if (intervals[i - 1].end > intervals[i].start) {
                return false; // Conflict found
            }
        }

        return true; // No conflicts
    }

    // ==================== EXAMPLE 5: Minimum Meeting Rooms ====================
    /**
     * Problem: Find minimum number of meeting rooms required.
     * LeetCode #253 (Meeting Rooms II)
     *
     * Input: [[1,4], [2,5], [7,9]]
     * Output: 2 (need 2 rooms: one for [1,4] and [2,5] overlap)
     *
     * APPROACH:
     * - Separate start and end times
     * - Sort both arrays
     * - Use two pointers to track active meetings
     */
    public static int findMinimumMeetingRooms(Interval[] meetings) {
        if (meetings.length == 0) return 0;

        // Separate start and end times
        int[] starts = new int[meetings.length];
        int[] ends = new int[meetings.length];

        for (int i = 0; i < meetings.length; i++) {
            starts[i] = meetings[i].start;
            ends[i] = meetings[i].end;
        }

        // Sort both arrays
        Arrays.sort(starts);
        Arrays.sort(ends);

        int minRooms = 0;
        int activeRooms = 0;
        int startPointer = 0;
        int endPointer = 0;

        // Process all meetings
        while (startPointer < meetings.length) {
            // If a meeting is starting before earliest ending meeting
            if (starts[startPointer] < ends[endPointer]) {
                activeRooms++; // Need a new room
                minRooms = Math.max(minRooms, activeRooms);
                startPointer++;
            } else {
                // A meeting ended, free up a room
                activeRooms--;
                endPointer++;
            }
        }

        return minRooms;
    }

    // ==================== EXAMPLE 6: Maximum CPU Load ====================
    /**
     * Problem: Find maximum CPU load at any time.
     *
     * Input: jobs = [[1,4,3], [2,5,4], [7,9,6]]
     *               [start, end, cpuLoad]
     * Output: 7 (at time 2-4, both first and second jobs run: 3+4=7)
     *
     * APPROACH: Similar to meeting rooms, but track sum instead of count
     */
    public static int findMaxCPULoad(int[][] jobs) {
        if (jobs.length == 0) return 0;

        // Sort by start time
        Arrays.sort(jobs, (a, b) -> Integer.compare(a[0], b[0]));

        // Min heap to track jobs by end time
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) ->
            Integer.compare(a[1], b[1])); // Compare by end time

        int maxLoad = 0;
        int currentLoad = 0;

        for (int[] job : jobs) {
            int start = job[0];
            int end = job[1];
            int load = job[2];

            // Remove jobs that have finished before current job starts
            while (!minHeap.isEmpty() && minHeap.peek()[1] <= start) {
                currentLoad -= minHeap.poll()[2]; // Subtract load
            }

            // Add current job
            minHeap.offer(job);
            currentLoad += load;

            // Update max load
            maxLoad = Math.max(maxLoad, currentLoad);
        }

        return maxLoad;
    }

    // ==================== EXAMPLE 7: Employee Free Time ====================
    /**
     * Problem: Find common free time intervals for all employees.
     * LeetCode #759 (Employee Free Time)
     *
     * Input: [[[1,3], [5,6]], [[2,3], [6,8]]]
     *        Employee1: busy 1-3, 5-6
     *        Employee2: busy 2-3, 6-8
     * Output: [[3,5]] (everyone free between 3 and 5)
     */
    public static List<Interval> findEmployeeFreeTime(List<List<Interval>> schedule) {
        List<Interval> result = new ArrayList<>();

        // Flatten all intervals into one list
        List<Interval> allIntervals = new ArrayList<>();
        for (List<Interval> employee : schedule) {
            allIntervals.addAll(employee);
        }

        // Sort by start time
        allIntervals.sort((a, b) -> Integer.compare(a.start, b.start));

        // Merge overlapping intervals
        List<Interval> merged = merge(allIntervals);

        // Free time = gaps between merged intervals
        for (int i = 1; i < merged.size(); i++) {
            Interval prev = merged.get(i - 1);
            Interval curr = merged.get(i);

            // Gap between prev.end and curr.start
            if (prev.end < curr.start) {
                result.add(new Interval(prev.end, curr.start));
            }
        }

        return result;
    }

    // ==================== MAIN: Test All Examples ====================
    public static void main(String[] args) {
        System.out.println("=== PATTERN 4: MERGE INTERVALS ===\n");

        // Test 1: Merge Intervals
        System.out.println("1. Merge Intervals:");
        List<Interval> intervals1 = Arrays.asList(
            new Interval(1, 4), new Interval(2, 5), new Interval(7, 9)
        );
        System.out.println("   Input: [[1,4], [2,5], [7,9]]");
        System.out.println("   Output: " + merge(intervals1) + "\n");

        // Test 2: Insert Interval
        System.out.println("2. Insert Interval:");
        List<Interval> intervals2 = Arrays.asList(
            new Interval(1, 3), new Interval(6, 9)
        );
        System.out.println("   Input: [[1,3], [6,9]], new=[2,5]");
        System.out.println("   Output: " + insert(intervals2, new Interval(2, 5)) + "\n");

        // Test 3: Intervals Intersection
        System.out.println("3. Intervals Intersection:");
        Interval[] arr1 = {new Interval(1, 3), new Interval(5, 6), new Interval(7, 9)};
        Interval[] arr2 = {new Interval(2, 3), new Interval(5, 7)};
        System.out.println("   Input: arr1=[[1,3], [5,6], [7,9]], arr2=[[2,3], [5,7]]");
        System.out.println("   Output: " + intersect(arr1, arr2) + "\n");

        // Test 4: Conflicting Appointments
        System.out.println("4. Can Attend All Appointments:");
        Interval[] appointments = {new Interval(1, 4), new Interval(2, 5), new Interval(7, 9)};
        System.out.println("   Input: [[1,4], [2,5], [7,9]]");
        System.out.println("   Output: " + canAttendAllAppointments(appointments) + "\n");

        // Test 5: Minimum Meeting Rooms
        System.out.println("5. Minimum Meeting Rooms:");
        Interval[] meetings = {new Interval(1, 4), new Interval(2, 5), new Interval(7, 9)};
        System.out.println("   Input: [[1,4], [2,5], [7,9]]");
        System.out.println("   Output: " + findMinimumMeetingRooms(meetings) + " rooms\n");

        // Test 6: Maximum CPU Load
        System.out.println("6. Maximum CPU Load:");
        int[][] jobs = {{1, 4, 3}, {2, 5, 4}, {7, 9, 6}};
        System.out.println("   Input: [[1,4,3], [2,5,4], [7,9,6]]");
        System.out.println("   Output: " + findMaxCPULoad(jobs) + "\n");

        // Test 7: Employee Free Time
        System.out.println("7. Employee Free Time:");
        List<List<Interval>> schedule = Arrays.asList(
            Arrays.asList(new Interval(1, 3), new Interval(5, 6)),
            Arrays.asList(new Interval(2, 3), new Interval(6, 8))
        );
        System.out.println("   Input: [[[1,3], [5,6]], [[2,3], [6,8]]]");
        System.out.println("   Output: " + findEmployeeFreeTime(schedule));
    }
}
