class Solution {
    public int solution(String t, String p) {
        int count = 0;
        int n = t.length();
        int m = p.length();
        
        long target = Long.parseLong(p);
        
        for(int i = 0; i <= n - m; i++){
            String str = t.substring(i, i + m);
            long num = Long.parseLong(str);
            
            if(num <= target){
                count++;
            }
        }

        
        return count;
    }
}