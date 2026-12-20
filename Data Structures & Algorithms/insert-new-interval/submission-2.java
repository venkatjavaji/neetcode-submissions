class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();

        int len = intervals.length;
        int counter = 0;
        //add all the intervals which are before newInterval
        while(counter<len && intervals[counter][1]<newInterval[0]) {
            result.add(intervals[counter]);
            counter++;
        }
        // update newInterval until it finds non-overlap
        // [[1,3],[4,6]] - [2,5]
        while(counter<len && intervals[counter][0]<=newInterval[1]) {
            newInterval[0] = Math.min(intervals[counter][0], newInterval[0]);
            newInterval[1] = Math.max(intervals[counter][1], newInterval[1]);
            counter++;
        }

        result.add(newInterval);

        while(counter<len) {
            result.add(intervals[counter++]);
        }
        return result.toArray(new int[result.size()][]);
    }

}
