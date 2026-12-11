class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> res = new ArrayList<>();
        int n = rowIndex +1;
        long ans = 1;
        res.add((int)ans);
        for(int i = 1;i<n;i++) {
            ans = ans * (n - i);
            ans = ans / i;
            res.add((int)ans);
        }
        return res;
    }
}