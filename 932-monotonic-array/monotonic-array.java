class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean monotone_inc = true;
        boolean monotone_des = true;
        for(int i = 0; i < nums.length - 1; i++){
            if(!(nums[i] <= nums[i + 1])){
                monotone_inc = false;
            }
            if(!(nums[i] >= nums[i + 1])){
                monotone_des = false;
            }        
        }
        if(monotone_inc == true || monotone_des == true)
            return true;
        else 
            return false;
    }
}