class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m=s.length(),n=sub.length();
        Map<Character,Set<Character>>map=new HashMap<>();
        for(int i=0;i<mappings.length;i++){
            map.computeIfAbsent(mappings[i][0],k->new HashSet<>()).add(mappings[i][1]);
        }
        for(int i=0;i<=m-n;i++){
            boolean matched=true;
            for(int j=0;j<n;j++){
                char sc=s.charAt(i+j);
                char tc=sub.charAt(j);
                if((sc!=tc)&&(!map.containsKey(tc)||!map.get(tc).contains(sc))){
                    matched=false;
                    break;
                }
            }
            if(matched){
                return true;
            }
        }
        return false;
    }
}