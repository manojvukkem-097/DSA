class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m=s.length(),n=sub.length();
        boolean[][]map=new boolean[128][128];
        for(char[]a:mappings){
            map[a[0]][a[1]]=true;
        }
        for(int i=0;i<=m-n;i++){
            boolean matched=true;
            for(int j=0;j<n;j++){
                char sc=s.charAt(i+j);
                char tc=sub.charAt(j);
                if((sc!=tc)&&(!map[tc][sc])){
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