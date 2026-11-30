class Solution {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        int m = players.length;
        int n = trainers.length;
        Arrays.sort(trainers);
        Arrays.sort(players);
        int i = 0;
        int j = 0;
        int matching = 0;
        if(n == 0 && m == 0){
            return 0;
        }

        while(i < m && j < n){
            if(players[i] <= trainers[j]){
                i++;
                j++;
                matching += 1;
            }else{
                j++;

            }
        }
        return matching;
    }
}