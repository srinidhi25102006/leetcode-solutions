class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr = new int[2];
        int j=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]+nums[j]==target){
                arr[0]=j;
                arr[1]=i;
            }
            if (j==i-1){
                j=0;
            }else{
                j++;
                i--;
            }
        }
        return arr;
        
    }
}