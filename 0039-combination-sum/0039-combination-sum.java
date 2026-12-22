class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> outer = new ArrayList<>();
        backtrack(0,candidates,target,new ArrayList<>(), outer);
        return outer;
    }
    public static void backtrack(int i, int[] candidates, int target, List<Integer> inner, List<List<Integer>> outer){
        //Base case => if(i>=nums.size && target>0)
        //Valid case if(i>nums.size && target == 0) consider the list in the answer list
        if(i>=candidates.length && target == 0){
            outer.add(new ArrayList<>(inner)); // outer.add(inner) is wrong because it stores refernce to the inner list, so later in the code if inner gets modified the elements in the outer list will also get modified. 
            return ;
        } 
        else if(i >= candidates.length && target != 0) return;
        else if(target <0) return;
        inner.add(candidates[i]);
        backtrack(i,candidates,target-candidates[i],inner,outer);
        inner.remove(inner.size()-1);
        backtrack(i+1,candidates,target,inner,outer);
    }
}