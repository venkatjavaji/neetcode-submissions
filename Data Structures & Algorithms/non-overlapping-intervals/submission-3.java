class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        //sort the intervals based on the end_time
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[1],b[1]));

        int l = intervals.length;
        int count = 1;
        int end = intervals[0][1];
        for(int i =1;i<l;i++) {
            if(end<=intervals[i][0]) {
                end = intervals[i][1];
                count++; 
            }
        }
        return  l - count;
    }
}
