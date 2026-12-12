class Solution {
    public long maxProduct(int[] nums) {
        long first=Integer.MIN_VALUE,second=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            long temp=first;
            if(first<Math.abs(nums[i])){
                first=Math.abs(nums[i]);
            }else if(second<Math.abs(nums[i])){
                second=Math.abs(nums[i]);
            }
            if(first!=temp&&second<temp){
                second=temp;
            }
        }
        return first*second*100000;
    }
}