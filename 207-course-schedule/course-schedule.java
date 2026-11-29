class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[]adj=new ArrayList[numCourses];
        for(int i=0;i<numCourses;i++){
            adj[i]=new ArrayList<>();
        }
        int count=0;
        for(int i=0;i<prerequisites.length;i++){
            adj[prerequisites[i][1]].add(prerequisites[i][0]);
        }
        int[]indegree=new int[numCourses];
        for(int i=0;i<adj.length;i++){
            for(int j=0;j<adj[i].size();j++){
                indegree[adj[i].get(j)]++;
            }
        }
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int i=q.poll();
            count++;
            for(int j:adj[i]){
                indegree[j]--;
                if(indegree[j]==0){
                    q.add(j);
                }
            }
        }
        return count==numCourses;
    }
}