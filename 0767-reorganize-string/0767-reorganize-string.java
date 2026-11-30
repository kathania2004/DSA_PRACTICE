class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        int[] freq = new int[26];
        StringBuilder result = new StringBuilder();
        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
            if(freq[ch - 'a'] > (n + 1) / 2){
                return "";
            }  
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Integer.compare(b.first,a.first)
        );
        

        for(char ch ='a';ch <= 'z';ch++){
            if(freq[ch - 'a'] > 0){
                pq.offer(new Pair(freq[ch - 'a'],ch));
            }
        }
        while(pq.size() >= 2){
            Pair p1 = pq.poll();
            Pair p2 = pq.poll();

            result.append(p1.second);
            p1.first--;
            result.append(p2.second);
            p2.first--;

            if(p1.first > 0){
                pq.offer(p1);
            }
            if(p2.first > 0){
                pq.offer(p2);
            }
        }
        if(!pq.isEmpty()){
            result.append(pq.peek().second);
        }
        return result.toString();
    }
}
class Pair{
    int first;
    char second;

    public Pair(int first,char second){
        this.first = first;
        this.second = second;
    }
}