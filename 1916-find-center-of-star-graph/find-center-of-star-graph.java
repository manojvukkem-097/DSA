class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,List<Integer>>adj=new HashMap<>();
        for(int[]edge:edges){
            int u=edge[0],v=edge[1];
            adj.computeIfAbsent(u,k->new ArrayList<>()).add(v);
            adj.computeIfAbsent(v,k->new ArrayList<>()).add(u);
        }
        Map<Integer,Integer>degree=new HashMap<>();
        for(int[]edge:edges){
            int u=edge[0],v=edge[1];
            degree.put(u,degree.getOrDefault(u,0)+1);
            degree.put(v,degree.getOrDefault(v,0)+1);
        }
        Queue<Integer>q=new LinkedList<>();
        for(Map.Entry<Integer,Integer>e:degree.entrySet()){
            if(e.getValue()==1){
                q.add(e.getKey());
            }
        }
        while(q.size()!=1){
            int node=q.poll();
            for(int i:adj.get(node)){
                degree.put(i,degree.get(i)-1);
                if(degree.get(i)==1){
                    q.add(i);
                }
            }
        }
        return q.poll();
    }
}