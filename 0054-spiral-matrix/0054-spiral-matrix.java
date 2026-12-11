class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int direction = 0;
        int m = matrix.length;
        int n = matrix[0].length;

        List<Integer> answer = new ArrayList<>();
        int top = 0;
        int bottom = m-1;
        int left = 0;
        int right = n-1;

        while(left <= right && bottom >= top){
            if(direction == 0){
                for(int i = left; i <= right; i++){
                    answer.add(matrix[top][i]);
                }
                direction = 1;
                top++;
            }
            else if(direction == 1){
                for(int i =  top; i <= bottom; i++){
                    answer.add(matrix[i][right]);
                }
                direction = 2;
                right--;
            }
            else if(direction == 2){
                for(int i = right; i >= left; i--){
                    answer.add(matrix[bottom][i]);
                }
                direction = 3;
                bottom --;
            }
            else{
                for(int i = bottom; i  >= top; i--){
                    answer.add(matrix[i][left]);
                }
                left++;
                direction = 0;
            }
        }
        return answer;
    }
}