class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        //Backtracking solution => _ _ _ 
        List<List<Integer>> outer = new ArrayList<>();
        takeOrRemove(0,nums,new ArrayList<>(), outer);
        return outer;
    }
    public static void takeOrRemove(int i, int[] nums, List<Integer> inner, List<List<Integer>> outer){
        if(i>=nums.length){
            outer.add(new ArrayList<>(inner)); //** 
            return;
        } 
        inner.add(nums[i]);
        takeOrRemove(i+1,nums,inner,outer);
        inner.remove(inner.size()-1);
        takeOrRemove(i+1,nums,inner,outer);
    }
}