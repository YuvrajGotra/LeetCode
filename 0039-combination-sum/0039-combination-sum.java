class Solution {
    public void subSet(int arr[], int k, int idx, int sum, List<List<Integer>> res, List<Integer> temp) {
        if(sum == k) {
            res.add(new ArrayList<>(temp));
            return ;
        }

        if(idx >= arr.length || sum > k ) {
            return;
        }
        

        temp.add(arr[idx]);
        sum += arr[idx];

        subSet(arr, k, idx, sum, res, temp);

        temp.remove(temp.size()-1);
        sum -= arr[idx];

        subSet(arr, k, idx+1, sum, res, temp);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        // Arrays.sort(candidates);

        subSet(candidates, target, 0, 0, res, temp);

        return res;
    }
}