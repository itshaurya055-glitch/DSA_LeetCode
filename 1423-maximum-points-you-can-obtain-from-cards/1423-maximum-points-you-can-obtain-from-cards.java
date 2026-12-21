class Solution {
    public int maxScore(int[] cardScore, int k) {
        //your code goes here
        int sum = 0;
        for(int i = 0; i < k; i++){
            sum = sum + cardScore[i];
        }
        int maxSum = sum;
        int right = cardScore.length -1;
        for(int i = k -1; i >= 0; i--){
            sum = sum - cardScore[i];
            sum = sum + cardScore[right];
            right--;
            maxSum = Math.max(maxSum, sum);

        }
        return maxSum;
    }
}