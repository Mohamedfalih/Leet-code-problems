class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0 ; i < numCourses ; i++){
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for(int[] p : prerequisites ){
            adj.get(p[1]).add(p[0]);
            indegree[p[0]]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0 ; i < numCourses ; i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }

        int count = 0;

        while(!q.isEmpty()){
            int course = q.poll();
            count++;

            for(int n : adj.get(course)){
                indegree[n]--;

                if(indegree[n] == 0){
                    q.offer(n);
                }
            }
        }
        
        return count == numCourses;
    }
}