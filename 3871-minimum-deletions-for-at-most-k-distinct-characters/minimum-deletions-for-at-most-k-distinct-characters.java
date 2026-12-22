class Solution {
    public int minDeletion(String s, int k) {
        int ans=0;
        int distinct=0;
        Map<Character,Integer>map=new HashMap<>();
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
            if(map.get(c)==1){
                distinct++;
            }
        }
        if(distinct==k)return 0;
        PriorityQueue<Map.Entry<Character,Integer>>pq=new PriorityQueue<>((a,b)->a.getValue()-b.getValue());
        pq.addAll(map.entrySet());
        while(distinct>k&&!pq.isEmpty()){
            Map.Entry<Character,Integer>entry=pq.poll();
            ans+=entry.getValue();
            distinct--;
        }
        return ans;
    }
}