class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        int[] dist = new int[n+1];
        int v =0;
        int u =0;
        int w = 0;
        for(int p[] : times){
            v = p[0];
            u = p[1];
            w = p[2];
            adj.get(v).add(new int[]{u,w});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[1], b[1]));
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0; 
        pq.offer(new int[]{k,0});
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int node = curr[0];
            int distance = curr[1];
            if(distance > dist[node]){
                continue;
            }
            for(int[] negibour : adj.get(node)){
                int newnode = negibour[0];
                int weight = negibour[1];
                int newdistance = weight + distance;
                if(newdistance < dist[newnode]){
                    dist[newnode] = newdistance;
                    pq.offer(new int[]{newnode,newdistance});
                }
            }
        }
        int x = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            x = Math.max(x, dist[i]);
        }
        return x;
    }
}