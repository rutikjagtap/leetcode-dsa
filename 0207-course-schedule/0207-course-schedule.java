class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] p : prerequisites){
            int course = p[0];
            int pr = p[1];
            adj.get(pr).add(course);
        }

        int[] indegree = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            for(int negibour: adj.get(i)){
                indegree[negibour]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        int index =0;
        while(!q.isEmpty()){
            int node = q.poll();
            index++;
            for(int negibour : adj.get(node)){
                indegree[negibour]--;
                if(indegree[negibour] == 0){
                    q.offer(negibour);
                }
            }        
        }
        if(index != numCourses){
            return false;
        }
        return true;
    }
}