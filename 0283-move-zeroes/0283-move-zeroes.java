class Solution {
    public void moveZeroes(int[] nums) {
        int slow = 0;
        for(int fast = 0;fast<nums.length;fast++) {
            if(nums[fast]!=0) {
                nums[slow] = nums[fast];
                slow++;
            }
        }
        for(slow = slow;slow<nums.length;slow++) {
            nums[slow] = 0;
        }
    }
}