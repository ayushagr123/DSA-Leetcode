class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> outer = new ArrayList<>();
        backtrack(0,nums,outer);
        return outer;
    }
    public static void backtrack(int indx,int[] nums,List<List<Integer>> outer){
        if(indx == nums.length) {
            List<Integer> ds = new ArrayList<>();
            for(int i:nums){
                ds.add(i);
            }
            outer.add(new ArrayList<>(ds));
            return;
        }
        for(int i = indx;i<nums.length;i++){
            swap(indx,i,nums);
            backtrack(indx+1,nums,outer);
            swap(i,indx,nums);
        }
    }
    public static void swap(int i, int indx, int[] nums){
        int sw = nums[i];
        nums[i] = nums[indx];
        nums[indx] = sw;
    }
}