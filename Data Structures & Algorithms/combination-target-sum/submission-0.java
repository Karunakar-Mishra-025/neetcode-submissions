class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans= new LinkedList<>();
        helper(nums,target,0,0,new ArrayList<>(),ans);
        return ans;
    }
    public void helper(int[] nums,int target,int index,int sum, List<Integer> current,List<List<Integer>> ans){
        if(sum==target){ 
            ans.add(new ArrayList<>(current));
            return;
        }
        if(index==nums.length){
            return;
        }
        if (sum > target) return;
        
        helper(nums,target,(index+1),sum,current,ans);
        current.add(nums[index]);
        sum+=nums[index];
        helper(nums,target,(index),sum,current,ans);
        sum-=nums[index];
        current.remove(current.size()-1);
        return;
    }
}
