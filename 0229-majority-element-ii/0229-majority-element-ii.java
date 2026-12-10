class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res = new ArrayList<>();
        Map <Integer,Integer> freq = new HashMap<>();
        int time = nums.length/3;
        for(int x:nums) {
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }
        for(Map.Entry<Integer,Integer> entry : freq.entrySet()){
            int count = entry.getValue();
            if(count>time) {
                res.add(entry.getKey());
            }
        }
        return res;
    }
}