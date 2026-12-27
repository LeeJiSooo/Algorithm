import java.util.*;
class Solution {
    public int[] solution(String[] keyinput, int[] board) {
        int n = keyinput.length;
        
        int col = board[0] / 2;
        int row = board[1] / 2;
        
        int a = 0;
        int b = 0;
        
        for(int i = 0; i < n; i++){
            String s = keyinput[i];
            
            if(s.equals("left") && a > -col){
                a = a - 1;
            }else if(s.equals("right") && a < col){
                a = a + 1;
            }else if(s.equals("up") && b < row){
                b = b + 1;
            }else if(s.equals("down") && b > -row){
                b = b - 1;
            }
        }
        
        int[] answer = new int[2];
        answer[0] = a;
        answer[1] = b;
        
        return answer;
    }
}