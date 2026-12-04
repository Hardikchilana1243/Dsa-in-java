class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        int m = wordDict.size();
        Boolean dp[] = new Boolean[n + 1];
        return helper(s , wordDict , 0 , dp);
    }
    public boolean helper(String s, List<String> wordDict , int i , Boolean dp[]) {
        if(i == s.length()) {
            return dp[i] = true;
        }
        if(dp[i] != null) return dp[i];
        for(String word : wordDict) {
            if(s.startsWith(word , i)) {
                if(helper(s , wordDict , i + word.length() , dp)) return dp[i] = true;
            }
        }
        return dp[i] = false;
    }
}