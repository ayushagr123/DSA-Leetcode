class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        String s = "";
        backtrack(n,0,result,s,0,0);
        return result;
    }
    public static void backtrack(int n,int index, List<String> res,String s,int open,int close){
        if(open>n || close>open) return;
        if(index >= 2*n){
            if(isValid(s) == true) res.add(s);
            return;
        }
        s = s + "(";
        open ++;
        backtrack(n,index+1,res,s,open,close);
        if (!s.isEmpty()) {
            s = s.substring(0, s.length() - 1);
            open --;
        }
        s = s + ")";
        close++;
        backtrack(n,index+1,res,s,open,close);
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