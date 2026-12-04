class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
    
        
        int idx = Integer.MAX_VALUE;
        for(int i = 0;i < n;i++){
            if(i <= (n - i - 1) && s.charAt(i) == s.charAt(n - i - 1)){
                return i;
            }
        }
        return -1;
    }
}