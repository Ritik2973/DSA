class Solution {
    public int[][] merge(int[][] intervals) {

        // Sort intervals based on starting value
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // Create an ArrayList to store merged intervals
        ArrayList<int[]> ans = new ArrayList<>();

        for (int i = 0; i < intervals.length; i++) {

            // If ArrayList is empty, add the first interval
            if (ans.size() == 0) {
                ans.add(intervals[i]);
            }

            else {
                // Get the last interval from ArrayList
                int[] last = ans.get(ans.size() - 1);

                // Check if intervals overlap
                if (intervals[i][0] <= last[1]) {

                    // Merge intervals
                    last[1] = Math.max(last[1], intervals[i][1]);
                }

                else {
                    // No overlap, add a new interval
                    ans.add(intervals[i]);
                }
            }
        }

        // Convert ArrayList into 2D array
        return ans.toArray(new int[ans.size()][]);
    }
}