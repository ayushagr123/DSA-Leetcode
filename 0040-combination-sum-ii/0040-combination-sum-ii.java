class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> outer = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(0,target,candidates,new ArrayList<>(), outer);
        return outer;
    }
    public static void backtrack(int indx, int target, int[] candidates, List<Integer> inner, List<List<Integer>> outer){
        if(target == 0){
            outer.add(new ArrayList<>(inner));
            return;
        } 
        for(int i = indx;i<candidates.length;i++){
            if(i>indx && candidates[i] == candidates[i-1]) continue;
            if(candidates[i]>target) break;
            inner.add(candidates[i]);
            backtrack(i+1,target-candidates[i],candidates,inner,outer);
            inner.remove(inner.size()-1);
        }
    }
}