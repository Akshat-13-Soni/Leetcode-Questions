class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> list = new ArrayList<>();
        helper("", 0, 0, n, list);
        return list;
    }
    private void helper(String s, int open, int close, int n, List<String> list){
        if(open==n && close==n){
            list.add(s);
            return;
        }
        if(open<n){
            helper(s+"(", open+1, close, n, list);
        }
        if(close<open){
            helper(s+")", open, close+1, n, list);
        }
    }
}