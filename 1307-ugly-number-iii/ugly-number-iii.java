class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low=0,high=(long)(2*1e9);
        long ab=lcm(a,b),bc=lcm(b,c),ca=lcm(c,a);
        long abc=lcm(ab,c);
        while(low<high){
            long m=low+(high-low)/2;
            long count=m/a+m/b+m/c-m/ab-m/bc-m/ca+m/abc;
            if(count>=n)high=m;
            else low=m+1;
        }
        return (int)low;
    }
    private long lcm(long a,long b){
        return (a*b)/gcd(a,b);
    }
    private long gcd(long a,long b){
        return b==0?a:gcd(b,a%b);
    }
}