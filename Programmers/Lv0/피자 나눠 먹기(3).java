import java.util.*;

class Solution {
    public int solution(int slice, int n) {
        int answer = 0;
        
        // (slice * a) / n >= 1
        // (slice * a) >= n
        // a >= n / slice
        
        answer = (int) Math.ceil((double) n / slice);
        
        return answer;
    }
}
