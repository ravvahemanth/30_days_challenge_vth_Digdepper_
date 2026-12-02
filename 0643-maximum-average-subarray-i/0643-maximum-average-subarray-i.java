class Solution {
    public double findMaxAverage(int[] arr, int k) {
        long sum = 0;
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        long maxSum = sum;
        int left = 0;
        int right = k - 1;

        while (right < arr.length - 1) {
            sum -= arr[left];
            left++;
            right++;
            sum += arr[right];
            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        return (double) maxSum / k;
    }
}