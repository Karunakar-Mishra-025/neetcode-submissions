
class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> ans = new LinkedList<>();

        Arrays.sort(nums);

        helper(nums, 0, new ArrayList<>(), ans);

        return ans;
    }

    public void helper(int[] nums, int index,
                       List<Integer> current,
                       List<List<Integer>> ans) {

        ans.add(new ArrayList<>(current));

        for (int i = index; i < nums.length; i++) {

            if (i > index && nums[i] == nums[i-1]) {
                continue;
            }

            current.add(nums[i]);

            helper(nums, i+1, current, ans);

            current.remove(current.size()-1);
        }
    }
}
