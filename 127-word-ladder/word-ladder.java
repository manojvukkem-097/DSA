class Solution {
    class node{
        String s;
        int n;
        node(String s,int n){
            this.s=s;
            this.n=n;
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String>set=new HashSet<>(wordList);
        if (!set.contains(endWord)) {
            return 0;
        }
        int n=wordList.size();
        Queue<node>q=new LinkedList<>();
        q.add(new node(beginWord,1));
        while(!q.isEmpty()){
            node item=q.poll();
            String top=item.s;
            int level=item.n;
            if(top.equals(endWord))return level;
            for(int i=0;i<top.length();i++){
                for(int j=0;j<26;j++){
                    String temp=top.substring(0,i)+(char)('a'+j)+top.substring(i+1);
                    if(set.contains(temp)){
                        q.add(new node(temp,level+1));
                        set.remove(temp);
                    }
                }
            }
        }
        return 0;
    }
}