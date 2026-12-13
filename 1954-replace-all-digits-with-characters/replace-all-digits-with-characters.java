class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        char[]ch=s.toCharArray();
        for(int i=1;i<n;i+=2){
            int d=ch[i]-'0';
            ch[i]=(char)(ch[i-1]+d);
        }
        return new String(ch);
    }
}