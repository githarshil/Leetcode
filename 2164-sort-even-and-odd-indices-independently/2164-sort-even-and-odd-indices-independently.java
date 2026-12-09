class Solution {
    public int[] sortEvenOdd(int[] nums) {
        int n = nums.length;
        int[] even = new int[(n + 1) / 2];
        int[] odd = new int[n / 2];
        int j = 0;
        int k = 0;
        for(int i = 0;i<n;i++) {
            if(i%2 == 0) {
                even[j] = nums[i];
                j++;
            }
            else{
                odd[k] = nums[i];
                k++;
            }
        }
        Arrays.sort(even);
        Arrays.sort(odd);
        reverse(odd);
        j=0;
        k=0;
        for(int i = 0;i<n;i++) {
            if(i%2 ==0) {
                nums[i] = even[j];
                j++;
            }
            else{
                nums[i] = odd[k];
                k++;
            }
        }
        return nums;
    }
    public void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}