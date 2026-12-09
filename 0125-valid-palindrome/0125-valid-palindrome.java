class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        
        int i = 0;
        int j = n - 1;
        if(n == 0 || n == 1){
            return true;
        }
        while(i <= j){
            char ch = Character.toLowerCase(s.charAt(i));
            if(!Character.isLetterOrDigit(ch)){
                i++;
                continue;
            }
            char ch1 = Character.toLowerCase(s.charAt(j));
            if(!Character.isLetterOrDigit(ch1)){
                j--;
                continue;
            }
          
            if(ch != ch1){
                return false;
            }else{
                i++;
                j--;
            }
        }
        return true;
    }
}