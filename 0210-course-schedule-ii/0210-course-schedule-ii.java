class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for(int[] p : prerequisites){
            int ps = p[0];
            int rs = p[1];
            adj.get(rs).add(ps);
        }

        for(int i=0;i<numCourses;i++){
            for(int child: adj.get(i)){
                indegree[child]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }
        int[] result = new int[numCourses];
        int index = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            result[index] = node;
            index++;
            for(int child : adj.get(node)){
                indegree[child]--;
                if(indegree[child] == 0){
                    q.offer(child);
                }
            }
        }
        if(index != numCourses){
            return new int[0];
        }
        return result;
        
    }
}