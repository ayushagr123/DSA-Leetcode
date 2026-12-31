class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        String s = "";
        backtrack(n,0,result, s);
        return result;
    }
    public static void backtrack(int n,int index, List<String> res,String s){
        if(index >= 2*n){
            if(isValid(s) == true) res.add(s);
            return;
        }
        s = s + "(";
        backtrack(n,index+1,res,s);
        if (!s.isEmpty()) {
            s = s.substring(0, s.length() - 1);
        }
        s = s + ")";
        backtrack(n,index+1,res,s);
    }
    public static boolean isValid(String s){
        int res = 0;
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i) == '(') res++;
            else res--;
            if(res < 0) return false;
        }
        if(res == 0) return true;
        else return false;
    }
}