class Solution {
    public int solution(int[][] board) {
        int answer = 0;
        int n = board.length;

        // 안전지대가 아닌 곳을 표시하기 위한 2차원 배열
        int[][] check_board = new int[n][n];
        
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                if(board[i][j] == 1) {

                    // 1인 경우에는 아래 로직 실행 시, Exception 발생할 수 있으므로 선처리 진행
                    if(n == 1) return 0; 
                    
                    check_board[i][j] = -1; // 지뢰 위치도 안전지대가 아님!
                    
                    if(i == 0) { // 첫번째 행 탐색할 경우
                        if(j == 0) {                            
							              check_board[i][j+1] = -1;
                            check_board[i+1][j] = -1;
                            check_board[i+1][j+1] = -1;
                        } else if(j == n-1) {
							              check_board[i][j-1] = -1;
                            check_board[i+1][j] = -1;
                            check_board[i+1][j-1] = -1;
                        } else {
							              check_board[i][j+1] = -1;
                            check_board[i+1][j] = -1;
                            check_board[i+1][j+1] = -1;
                            check_board[i][j-1] = -1;
                            check_board[i+1][j] = -1;
                            check_board[i+1][j-1] = -1;
                        }
                       
                    } else if(i == n-1) { // 마지막 행 탐색할 경우
                        if(j == 0) {                            
							              check_board[i][j+1] = -1;
                            check_board[i-1][j] = -1;
                            check_board[i-1][j+1] = -1;
                        } else if(j == n-1) {
							              check_board[i][j-1] = -1;
                            check_board[i-1][j] = -1;
                            check_board[i-1][j-1] = -1;
                        } else {
							              check_board[i][j+1] = -1;
                            check_board[i-1][j] = -1;
                            check_board[i-1][j+1] = -1;
                            check_board[i][j-1] = -1;
                            check_board[i-1][j] = -1;
                            check_board[i-1][j-1] = -1;
                        }
                    } else { // 첫번쨰와 마지막 행 사이를 탐색할 경우
                        if(j == 0) {                            
                            check_board[i-1][j] = -1;
                            check_board[i-1][j+1] = -1;
                            check_board[i][j+1] = -1;
                            check_board[i+1][j+1] = -1;
                            check_board[i+1][j] = -1;
                        } else if(j == n-1) {
                            check_board[i-1][j] = -1;
                            check_board[i-1][j-1] = -1;
                            check_board[i][j-1] = -1;
                            check_board[i+1][j-1] = -1;
                            check_board[i+1][j] = -1;
                        } else {
                            check_board[i-1][j] = -1;
                            check_board[i-1][j+1] = -1;
                            check_board[i][j+1] = -1;
                            check_board[i+1][j+1] = -1;
                            check_board[i+1][j] = -1;
                            check_board[i-1][j] = -1;
                            check_board[i-1][j-1] = -1;
                            check_board[i][j-1] = -1;
                            check_board[i+1][j-1] = -1;
                            check_board[i+1][j] = -1;
                        }
                    }
                    
                }
            }
        }

        // -1 갯수의 총합을 구함
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                if(check_board[i][j] == 0) answer++;
            }
        }
        
        return answer;
    }
}
