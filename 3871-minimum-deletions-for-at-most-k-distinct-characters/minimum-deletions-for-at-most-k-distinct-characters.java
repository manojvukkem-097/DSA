class Solution {
    public int minDeletion(String s, int k) {
        int[]map=new int[26];
        int distinct=0;
        for(int i=0;i<s.length();i++){
            int x=s.charAt(i)-'a';
            if(map[x]==0){
                distinct++;
            }
            map[x]++;
        }
        if(distinct<=k)return 0;
        int ans=0;
        while(distinct>k){
            int min=Integer.MAX_VALUE;
            int index=-1;
            for(int i=0;i<26;i++){
                if(map[i]!=0&&min>map[i]){
                    min=map[i];
                    index=i;
                }
            }
            ans+=map[index];
            map[index]=0;
            distinct--;
        }
        return ans;
    }
}