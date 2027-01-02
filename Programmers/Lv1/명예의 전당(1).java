import java.util.Arrays;

class Solution {
    public int[] solution(int k, int[] score) {
        int[] answer = new int[score.length];
        int[] tmp = new int[k+1];
        
        for(int day=1; day<=score.length; day++) {
            tmp[0] = score[day-1];
            
            Arrays.sort(tmp);
            
            if(day <= k) {
                answer[day-1] = tmp[k-(day-1)];
            } else {
                answer[day-1] = tmp[1];
            }
            
        }
        
        return answer;
    }
}
