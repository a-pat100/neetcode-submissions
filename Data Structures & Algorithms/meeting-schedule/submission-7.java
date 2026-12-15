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
        Collections.sort(intervals,(a,b)->(a.start-b.start));
        if(intervals.isEmpty()) return true;

        
        Interval interval  = intervals.get(0);

        int previous_end = interval.end;

        for(int i = 1 ; i < intervals.size(); i++){
            interval  = intervals.get(i);
            if(previous_end > interval.start) return false;
            previous_end = interval.end;
        }

        return true;
    }
}
