class Solution {
    public long maxProduct(int[] nums) {
        long first=Integer.MIN_VALUE,second=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            long temp=Math.abs(nums[i]);
            if(first<Math.abs(nums[i])){
                second=first;
                first=temp;
            }else if(second<temp){
                second=temp;
            }
        }
        return first*second*100000;
    }
}