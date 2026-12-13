class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i+=2){
            char c=s.charAt(i);
            int d=0;
            if(i+1<n)d=s.charAt(i+1)-'0';
            sb.append(c);
            if(i!=n-1)sb.append((char)(c+d));
        }
        return sb.toString();
    }
}