class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = heights.length;
        HashMap<Integer,String> map = new HashMap<>();
        for(int i = 0;i < n;i++){
            map.put(heights[i],names[i]);
        }
        Arrays.sort(heights);
        int left = 0;
        int right = n - 1;
        while(left < right){
            int temp = heights[left];
            heights[left] = heights[right];
            heights[right] = temp;
            left++;
            right--;
        }
        String[] res = new String[n];
        for(int i = 0;i < n;i++){
            String s = map.get(heights[i]);
            res[i] = s;
        }
        return res;  
    }
}