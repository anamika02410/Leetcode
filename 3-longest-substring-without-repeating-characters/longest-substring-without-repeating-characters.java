class Solution {
    public int lengthOfLongestSubstring(String s) {
        return solve(s);
    }
    public int solve(String s){
        HashSet<Character> set=new HashSet<>();
        int si=0;
        int ei=0;
        int ans=0;
        while(ei<s.length()){
            char ch=s.charAt(ei);
            while(set.contains(ch)){
                set.remove(s.charAt(si));
                si++;
            }
            set.add(ch);
            ans=Math.max(ans,ei-si+1);
            ei++;
        }
        return ans;

    }
}