class Solution {
    public int longestSquareStreak(int[] nums) {
        int n = nums.length;
        if(n==0) return 0;
        int longest = 1;
        Set<Long> set = new HashSet<>();
        for(int i = 0;i<n;i++) {
            set.add(Long.valueOf(nums[i]));
        }
        for(long item: set) {
            if(!set.contains(Math.sqrt(item))) {
                int count = 1;
                long x = item;
                while(set.contains(x*x)) {
                    x = x*x;
                    count++;
                }
                longest = Math.max(longest,count);
            }
        }
        if(longest == 1) {
            return -1;
        }
        return longest;
    }
}