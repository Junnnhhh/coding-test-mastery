import java.util.Arrays;

class Solution {
    public int solution(int[] mats, String[][] park) {

        int parkRowLen = park.length; // 공원의 세로 길이
        int parkColLen = park[0].length; // 공원의 가로 길이
        
        int maxSize = 0;
        
        for(int i=0; i<parkRowLen; i++) {
            for(int j=0; j<parkColLen; j++) {
                
                int rowDist = 0; 
                int colDist = 0;
                    
                boolean isSquare = true;
                               
                if("-1".equals(park[i][j])) {
                    for(int r=i; r<parkRowLen; r++) {
                        if(!"-1".equals(park[r][j])) break;   
                        rowDist++;
                    }
                    
                    for(int c=j; c<parkColLen; c++) {
                        if(!"-1".equals(park[i][c])) break;   
                        colDist++;
                    }
                    
                    int minDist = rowDist > colDist ? colDist : rowDist;
                    
                    for(int r=i; r<i+minDist && r<parkRowLen; r++) {
                        for(int c=j; c<j+minDist && c<parkColLen; c++) {
                            if(!"-1".equals(park[r][c])) {
                                isSquare = false;
                                break;
                            }
                        }
                    }
                    
                    if(isSquare && maxSize < minDist) {
                        maxSize = minDist;
                    }

                } else {
                    continue;
                }
            }
        }
        
        int maxT = maxSize;
        
        return Arrays.stream(mats).filter(n -> n <= maxT).max().orElse(-1);
    }
}
