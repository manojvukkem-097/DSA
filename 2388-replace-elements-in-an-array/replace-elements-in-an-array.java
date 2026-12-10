class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int key=operations[i][0];
            int value=operations[i][1];
            int index=map.get(key);
            map.put(value,index);
            nums[index]=value;
        }
        return nums;
    }
}