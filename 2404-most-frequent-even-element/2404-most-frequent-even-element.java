class Solution {
    public int mostFrequentEven(int[] nums) {
        Map<Integer,Integer> freq = new HashMap<>();
        for(int x: nums) {
            if(x%2 == 0){
                freq.put(x,freq.getOrDefault(x,0)+1);
            }
        }
        int max = 0;
        int num = 0;
        for(Map.Entry<Integer,Integer> entry: freq.entrySet()) {
            int count = entry.getValue();
            if(count>max) {
                num = entry.getKey();
                max = count;
            }
            else if(count == max && entry.getKey() < num) {
                num = entry.getKey();
                max = count;
            }
        }
        if(max>0) {
            return num;
        }
        return -1;
    }
}