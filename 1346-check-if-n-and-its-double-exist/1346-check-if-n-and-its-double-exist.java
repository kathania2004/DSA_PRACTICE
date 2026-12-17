class Solution {
    public boolean checkIfExist(int[] arr) {
        int n = arr.length;
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0;i < n;i++){
            int num = arr[i];
            if(set.contains(2 * num) || num % 2 == 0 && set.contains(num / 2)){
                return true;
            }
            set.add(num);
        }
        return false;
        
    }
}