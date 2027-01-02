class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                set.add(ch - '0');
            }
        }
        ArrayList<Integer> list = new ArrayList<>(set);
        Collections.sort(list);
        if(set.size() < 2){
            return -1;
        }
        return list.get(set.size() - 2);
    }
}