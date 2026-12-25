class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new LinkedList<>();
        helper(nums,0,new ArrayList<>(),ans);
        return ans;
    }
    void helper(int[] nums,int index,List<Integer> current, List<List<Integer>> ans){
        if(index==nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }
        helper(nums,index+1,current,ans);
        current.add(nums[index]);
        helper(nums,index+1,current,ans);

        current.remove(current.size()-1);
        
    }
}
