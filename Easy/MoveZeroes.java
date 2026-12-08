class Solution {
    public void moveZeroes(int[] nums) {
        
        int[] ans = new int[nums.length];
        int k = 0;
        for(int i = 0; i < nums.length; i++){
            if (nums[i] != 0){
                nums[k] = nums[i];
                if(k != i){
                    nums[i] = 0;
                }
                k++;
            }
        }
    }
}
