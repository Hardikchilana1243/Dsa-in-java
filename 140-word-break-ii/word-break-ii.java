class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        int m = wordDict.size();
        List<String> dp[] = new ArrayList [n + 1];
        return helper(s , wordDict , 0 , dp);
    }
    public List<String> helper(String s, List<String> wordDict , int i , List<String> dp[]) {
        if(i == s.length()) {
            List<String> base = new ArrayList<>();
            base.add("");
            return base;
        }
       
        if(dp[i] != null) return dp[i];
        List<String> list = new ArrayList<>();
        for(String word : wordDict) {
            if(s.startsWith(word , i)) {
                List<String> rem = helper(s , wordDict , i + word.length() , dp);
                for(String str : rem) {
                    if(str.equals("")) {
                        list.add(word);
                    }
                    else {
                        list.add(word + " " + str);
                    }
                }
            }
        }
        return dp[i] = list;
    }
}