class Solution {
    public int findDuplicate(int[] nums) {
        List<Integer> arr=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(arr.isEmpty() || !arr.contains(nums[i])) {
                arr.add(nums[i]);
            }else{
                return nums[i];
            }
        }
        return -1;
    }
}
