
class MaxSubSum {
    public int maxAbsoluteSum(int[] nums) {

        int currentMax = 0;
        int currentMin = 0;

        int maxSum = 0;
        int minSum = 0;

        for (int num : nums) {

            currentMax = Math.max(0, currentMax + num);
            currentMin = Math.min(0, currentMin + num);

            maxSum = Math.max(maxSum, currentMax);
            minSum = Math.min(minSum, currentMin);
        }

        return Math.max(maxSum, Math.abs(minSum));
    }
}
