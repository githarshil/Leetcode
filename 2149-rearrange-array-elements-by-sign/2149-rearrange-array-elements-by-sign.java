class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] result = new int[nums.length];
        int n = nums.length;
        int[] pos = new int[n/2];
        int[] neg = new int[n/2];
        int k= 0;
        int j = 0;
        for(int i = 0;i<n;i++) {
            if(nums[i]>0 ) {
                pos[j] = nums[i];
                j++;
            }
            else {
                neg[k] = nums[i];
                k++;
            }
        }
        for(int i = 0;i<n/2;i++) {
            nums[i*2] = pos[i];
            nums[i*2+1] = neg[i];
        }
        return nums;
    }
}