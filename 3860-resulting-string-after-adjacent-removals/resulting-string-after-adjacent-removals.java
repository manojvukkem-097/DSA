class Solution {
    public String resultingString(String s) {
        Stack<Character>st=new Stack<>();
        int i=0;
        st.push(s.charAt(i++));
        while(i<s.length()){
            if(!st.isEmpty()&&(Math.abs(s.charAt(i)-st.peek())==1||(s.charAt(i)=='a'&&st.peek()=='z')||(s.charAt(i)=='z'&&st.peek()=='a'))){
                st.pop();
                i++;
            }else{
                st.push(s.charAt(i++));
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}