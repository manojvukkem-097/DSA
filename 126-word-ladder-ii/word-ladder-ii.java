class Solution {
    Map<String,Integer>map;
    List<List<String>>ans;
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        ans=new ArrayList<>();
        map=new HashMap<>();
        Set<String>set=new HashSet<>(wordList);
        if(!set.contains(endWord))return ans;
        Queue<String>q=new LinkedList<>();
        q.add(beginWord);
        map.put(beginWord,1);
        set.remove(beginWord);
        while(!q.isEmpty()){
            String top=q.poll();
            if(top.equals(endWord)){
                break;
            }
            int level=map.get(top);
            for(int i=0;i<top.length();i++){
                for(int j=0;j<26;j++){
                    String temp=top.substring(0,i)+(char)('a'+j)+top.substring(i+1);
                    if(set.contains(temp)){
                        q.add(temp);
                        map.put(temp,level+1);
                        set.remove(temp);
                    }
                }
            }
        }
        List<String>temp=new ArrayList<>();
        temp.add(endWord);
        if(map.containsKey(endWord)){
            dfs(endWord,temp,beginWord);
        }
        return ans;
    }
    private void dfs(String endWord,List<String>temp,String beginWord){
        if(endWord.equals(beginWord)){
            List<String>path=new ArrayList<>(temp);
            Collections.reverse(path);
            ans.add(path);
            return;
        }
        int level=map.get(endWord);
        for(int i=0;i<endWord.length();i++){
            for(int j=0;j<26;j++){
                String s=endWord.substring(0,i)+(char)('a'+j)+endWord.substring(i+1);
                if(map.containsKey(s)&&map.get(s)+1==level){
                    temp.add(s);
                    dfs(s,temp,beginWord);
                    temp.remove(temp.size()-1);
                }
            }
        }
    }
}