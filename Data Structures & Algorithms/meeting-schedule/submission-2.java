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
        int min = 0;
        int max = 0;
        int length = intervals.size() - 1;
        
        List<Interval> temp = intervals;
        temp.sort((a, b) -> Integer.compare(a.start, b.start));
        temp.forEach((v) -> System.out.println(v.start + " - " + v.end));
        for (int i = 0; i <= length; i++) {
            if (i == 0) continue;
            if(temp.get(i).start < temp.get(i-1).end) return false;
        }
        return true;
    }
}
