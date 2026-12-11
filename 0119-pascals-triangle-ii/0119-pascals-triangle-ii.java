
class Solution {
    public List<Integer> getRow(int rowIndex) {

        List<Integer> arr = new ArrayList<>();
        int[] ans = new int[rowIndex + 1];

        ans[0] = 1;

        for(int j = 1; j <= rowIndex; j++){
            for(int i = j; i >= 1; i--){
                ans[i] = ans[i] + ans[i-1];
            }
        }

        for(int i = 0; i <= rowIndex; i++){
            arr.add(ans[i]);
        }

        return arr;
    }
}
