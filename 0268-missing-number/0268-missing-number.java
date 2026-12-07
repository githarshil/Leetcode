class Solution {
    public int missingNumber(int[] nums) {
        int i = 0;
        int xor1 = 0;
        int xor2 = 0;
        int n = nums.length;
        for(i=1;i<=n;i++) {
            xor1 ^= i;
        }
        for(int j = 0;j<n;j++) {
            xor2 ^= nums[j];
        }
        return xor1^xor2;
    }
}