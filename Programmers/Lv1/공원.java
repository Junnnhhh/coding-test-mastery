import java.util.Arrays;

class Solution {
    public int solution(int[] mats, String[][] park) {

        int rows = park.length;
        int cols = park[0].length;
        
        int[][] dp = new int[rows+1][cols+1];
        
        int maxSize = 0;
        
        for(int i=1; i<rows+1; i++) {
            for(int j=1; j<cols+1; j++) {
                
                if("-1".equals(park[i-1][j-1])) {
                    dp[i][j] = Math.min(dp[i-1][j], Math.min(dp[i][j-1], dp[i-1][j-1])) + 1;
                }
                
                maxSize = Math.max(maxSize, dp[i][j]);
            }
        }
        
        
        final int max = maxSize;

        return Arrays.stream(mats)
                .filter(n -> n <= max)
                .max()
                .orElse(-1);
    }
}
