class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        int t=0;
       for(int i=0;i<nums.length;i++){
        if(nums[i]!=i){
            return i;
            
        }
t=i;
       }
       return t+1; 
    }
}