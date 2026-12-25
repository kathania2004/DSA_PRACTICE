class Solution {
    public int numberOfSpecialChars(String word) {
        int[] lowerCase = new int[26];
        Arrays.fill(lowerCase,-1);
        int[] upperCase = new int[26];
        Arrays.fill(upperCase,-1);
        int n = word.length();
        for(int i = 0;i < n;i++){
            char ch = word.charAt(i);
            if(Character.isLowerCase(ch)){
                lowerCase[ch - 'a'] = i;
            }else{
                if(upperCase[ch - 'A'] == -1){
                    upperCase[ch - 'A'] = i;
                }
            }
        }
        int count = 0;
        for(int i = 0;i < 26;i++){
            if(lowerCase[i] != -1 && upperCase[i] != -1 && lowerCase[i] < upperCase[i]){
                count++;
            }
        }
        return count;
    }
}