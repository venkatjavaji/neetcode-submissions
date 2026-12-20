/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {

        //sort the intervals on the end_time
        Collections.sort(intervals, (a,b) -> Integer.compare(a.end, b.end));

        for(int i=1;i<intervals.size();i++) {
            if(intervals.get(i-1).end > intervals.get(i).start) return false;
        }

        return true;

    }
}
