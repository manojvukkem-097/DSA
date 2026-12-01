class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[]ans=new int[numCourses];
        List<Integer>[]adj=new ArrayList[numCourses];
        for(int i=0;i<numCourses;i++){
            adj[i]=new ArrayList<>();
        }
        for(int i=0;i<prerequisites.length;i++){
            adj[prerequisites[i][1]].add(prerequisites[i][0]);
        }
        List<Integer>result=iscycle(numCourses,adj);
        if(result.size()!=numCourses)return new int[]{};
        for(int i=0;i<numCourses;i++){
            ans[i]=result.get(i);
        }
        return ans;
    }
    private List<Integer> iscycle(int n,List<Integer>[]adj){
        int[]indegree=new int[n];
        for(int i=0;i<n;i++){
            for(int j:adj[i]){
                indegree[j]++;
            }
        }
        Queue<Integer>q=new LinkedList<>();
        List<Integer>ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int top=q.poll();
            ans.add(top);
            for(int j:adj[top]){
                indegree[j]--;
                if(indegree[j]==0){
                    q.add(j);
                }
            }
        }
        return ans;
    }
}