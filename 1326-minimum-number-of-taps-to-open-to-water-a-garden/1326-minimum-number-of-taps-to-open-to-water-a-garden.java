class Solution {
    public int minTaps(int n, int[] ranges) {
        int m = ranges.length;
        int taps = 0;
        int[] range = new int[m];
        Arrays.fill(range,0);
        for(int i = 0;i < m;i++){
            int start = Math.max(0,i - ranges[i]);
            int end = Math.min(n,i + ranges[i]);
            range[start] = Math.max(range[start],end);
        }
        int currEnd = 0;
        int maxEnd = 0;
        for(int i = 0;i <= n;i++){
            if(i > maxEnd){
                return -1;
            }
            if(i > currEnd){
                taps++;
                currEnd = maxEnd;
                
            }
            maxEnd = Math.max(maxEnd,range[i]);
        }
        return taps;
    }
}