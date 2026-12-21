class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0;
        for(int i = 0; i < k; i++){
            sum = sum + cardPoints[i];
        }
        int right = cardPoints.length - 1;
        int maxSum = sum;
        for(int i = k-1; i >=0; i--){
            sum = sum - cardPoints[i];
            sum = sum + cardPoints[right];
            right--;
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }
}