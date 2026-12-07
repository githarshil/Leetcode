class Solution {
    public int majorityElement(int[] nums) {
        Map <Integer,Integer> freq = new HashMap<>();
        for(int x : nums) {
            freq.put(x,freq.getOrDefault(x,0)+1);
        }
        int max = 0;
        int num = 0;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if(entry.getValue() > max) {
                max = entry.getValue();
                num = entry.getKey();
            }
        }
        return num;
    }
}