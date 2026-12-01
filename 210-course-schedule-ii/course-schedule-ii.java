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
        List<Integer>result=new ArrayList<>();
        int[]indegree=new int[numCourses];
        for(int i=0;i<numCourses;i++){
            for(int j:adj[i]){
                indegree[j]++;
            }
        }
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int top=q.poll();
            result.add(top);
            for(int j:adj[top]){
                indegree[j]--;
                if(indegree[j]==0){
                    q.add(j);
                }
            }
        }
        if(result.size()!=numCourses)return new int[]{};
        for(int i=0;i<numCourses;i++){
            ans[i]=result.get(i);
        }
        return ans;
    }
}