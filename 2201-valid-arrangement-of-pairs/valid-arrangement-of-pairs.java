class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer,List<Integer>>adj=new HashMap<>();
        Map<Integer,Integer>indegree=new HashMap<>();
        Map<Integer,Integer>outdegree=new HashMap<>();
        for(int i=0;i<pairs.length;i++){
            int u=pairs[i][0];
            int v=pairs[i][1];
            adj.computeIfAbsent(u,k->new ArrayList<>()).add(v);
            indegree.put(v,indegree.getOrDefault(v,0)+1);
            outdegree.put(u,outdegree.getOrDefault(u,0)+1);
        }
        int startnode=pairs[0][0];
        for(int u:outdegree.keySet()){
            if(outdegree.getOrDefault(u,0)-indegree.getOrDefault(u,0)==1){
                startnode=u;
                break;
            }
        }
        List<Integer>path=new ArrayList<>();
        Stack<Integer>s=new Stack<>();
        s.push(startnode);
        while(!s.isEmpty()){
            int curr=s.peek();
            if(adj.containsKey(curr)&&!adj.get(curr).isEmpty()){
                int top=adj.get(curr).remove(adj.get(curr).size()-1);
                s.push(top);
            }else{
                path.add(curr);
                s.pop();
            }
        }
        Collections.reverse(path);
        int[][]ans=new int[path.size()-1][2];
        for(int i=0;i<path.size()-1;i++){
            ans[i][0]=path.get(i);
            ans[i][1]=path.get(i+1);
        }
        return ans;
    }
}