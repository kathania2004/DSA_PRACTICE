class Solution {
    public int constrainedSubsetSum(int[] nums, int k) {
        int n = nums.length;
        int[] t = new int[n];

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.first, a.first)
        );

        t[0] = nums[0];

        pq.offer(new Pair(t[0], 0));

        int result = t[0];

        for (int i = 1; i < n; i++) {

            // Remove elements outside the window
            while (!pq.isEmpty() && i - pq.peek().second > k) {
                pq.poll();
            }

            // DP transition
            t[i] = nums[i] + Math.max(0, pq.peek().first);

            // Insert current DP value and index
            pq.offer(new Pair(t[i], i));

            result = Math.max(result, t[i]);
        }

        return result;
    }
}

class Pair {
    int first;
    int second;

    Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}