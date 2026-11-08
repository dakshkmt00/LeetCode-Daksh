class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(candidates, target, 0, new ArrayList<>(), ans);
        return ans;
    }
    public void solve(int[] arr, int target, int i, List<Integer> list, List<List<Integer>> ans) {
        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        if (i == arr.length || target < 0) {
            return;
        }
        int a = arr[i];
        list.add(a);
        solve(arr, target - a, i, list, ans);
        list.remove(list.size() - 1);
        solve(arr, target, i + 1, list, ans);
    }
}