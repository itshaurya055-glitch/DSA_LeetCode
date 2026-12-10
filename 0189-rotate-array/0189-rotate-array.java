class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k %n;
        rotatearr(nums,0,n-1);
        rotatearr(nums,0,k-1);
        rotatearr(nums,k,n-1);
    }
    void rotatearr(int[] nums, int left,int right){
        while(left <= right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}