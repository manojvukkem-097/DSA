class Solution {
    int[]parent;
    int[]rank;
    private int find(int x){
        if(parent[x]!=x){
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }
    private void union(int x,int y){
        int rx = find(x);
        int ry = find(y);
        if(find(rx)==find(ry))return;
        if(rank[rx]<rank[ry]){
            parent[rx]=ry;
        }else if(rank[rx]>rank[ry]){
            parent[ry]=rx;
        }else{
            parent[ry]=rx;
            rank[rx]++;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        parent=new int[n];
        rank=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        for(int i=0;i<pairs.size();i++){
            union(pairs.get(i).get(0),pairs.get(i).get(1));
        }
        Map<Integer,PriorityQueue<Character>>map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.computeIfAbsent(find(i),k->new PriorityQueue<>()).add(s.charAt(i));
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            int root=find(i);
            sb.append(map.get(root).poll());
        }
        return sb.toString();
    }
}