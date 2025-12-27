class Solution {
    public int[] twoSum(int[] nums, int target) {
        List ls = Arrays.stream(nums).boxed().toList();
        for(int i=0; i<nums.length; i++) if(ls.contains(target-nums[i]) && ls.indexOf(target-nums[i])!=i) return new int[]{i, ls.indexOf(target-nums[i])};
        return new int[]{0,0};
    }
}