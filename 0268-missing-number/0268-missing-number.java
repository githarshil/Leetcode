class Solution {
    public int missingNumber(int[] nums) {
        int i = 0;
        int n = nums.length;
        int sum1 = 0;
        int sum = n * (n+1) / 2;
        for(i = 0;i<n;i++) {
            sum1 += nums[i];
        }
        return sum - sum1;
    }
}