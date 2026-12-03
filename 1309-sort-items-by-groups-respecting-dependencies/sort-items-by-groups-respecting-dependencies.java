class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i=0;i<n;i++){
            if(group[i]<0)group[i]=m++;
        }
        List<List<Integer>>grouporder=new ArrayList<>(m);
        int[]groupin=new int[m];
        List<List<Integer>>itemorder=new ArrayList<>();
        int[]itemin=new int[n];
        for(int i=0;i<m;i++){
            grouporder.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            itemorder.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            for(int j:beforeItems.get(i)){
                itemorder.get(j).add(i);
                itemin[i]++;
                if(group[i]!=group[j]){
                    grouporder.get(group[j]).add(group[i]);
                    groupin[group[i]]++;
                }
            }
        }
        List<Integer>groups=topo(grouporder,groupin,m),items=topo(itemorder,itemin,n);
        if(groups.size()==0||items.size()==0)return new int[]{};
        Map<Integer,List<Integer>>map=new HashMap<>();
        for(int item:items){
            map.computeIfAbsent(group[item],k->new ArrayList<>()).add(item);
        }
        List<Integer>ans=new ArrayList<>();
        for(int g:groups){
            ans.addAll(map.getOrDefault(g,new ArrayList<>()));
        }
        return ans.stream().mapToInt(i->i).toArray();
    }
    private List<Integer>topo(List<List<Integer>>adj,int[]indegree,int n){
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        List<Integer>ans=new ArrayList<>();
        while(!q.isEmpty()){
            int top=q.poll();
            ans.add(top);
            for(int j:adj.get(top)){
                indegree[j]--;
                if(indegree[j]==0){
                    q.add(j);
                }
            }
        }
        return ans.size()==n?ans:new ArrayList<>();
    }
}