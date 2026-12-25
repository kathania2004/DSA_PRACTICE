class Solution {
    public int numberOfSpecialChars(String word) {
        int[] lowerCase = new int[26];
        int[] upperCase = new int[26];
        
        int n = word.length();
        for(int i = 0;i < n;i++){
            char ch = word.charAt(i);
            if(Character.isLowerCase(ch)){
                lowerCase[ch - 'a']++;
            }else{
                upperCase[ch - 'A']++;
            }
        }
        int count = 0;
        for(int i = 0; i < 26;i++){
            if(lowerCase[i] >= 1 && upperCase[i] >= 1){
                count++;
            }

        }
        return count;
    }
}