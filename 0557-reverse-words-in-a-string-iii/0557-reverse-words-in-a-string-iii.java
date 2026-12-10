class Solution {
    public String reverseWords(String s) {
        int n = s.length();
        StringBuilder str = new StringBuilder(n);
        for(char ch : s.toCharArray()){
            str.append(ch);
        }
        int i = 0;
        for(int j = 1;j < n;j++){
            if(str.charAt(j) == ' '){
                
                str.replace(i,j,new StringBuilder(str.substring(i,j)).reverse().toString());
                i = j + 1;
                
            }
            if(j == n - 1){
                str.replace(i,j + 1,new StringBuilder(str.substring(i,j + 1)).reverse().toString());
            }
        }
        
        
        return str.toString();
    }
    
    
}