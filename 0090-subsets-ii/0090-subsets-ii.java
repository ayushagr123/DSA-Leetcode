class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> outer = new ArrayList<>();
        backtrack(0,nums,outer,new ArrayList<>());
        return outer;
    }
    public static void backtrack(int indx, int[] nums, List<List<Integer>> outer, List<Integer> inner){
        outer.add(new ArrayList<>(inner));
        if(indx>=nums.length) return;
        for(int i = indx;i<nums.length;i++){
            if(i>indx && nums[i] == nums[i-1]){
                continue;
            }
            inner.add(nums[i]);
            backtrack(i+1,nums,outer,inner);
            inner.remove(inner.size()-1);
        }
    }
}