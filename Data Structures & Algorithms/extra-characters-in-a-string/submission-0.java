class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        return minExtraChar(s,Arrays.asList(dictionary));
    }

    public static int minExtraChar(String s, List<String> wordDict) {
        int n = s.length();
        int maxLen = Integer.MIN_VALUE;
        int dp[] = new int[n+1];
        int count = 0;
        dp[0] = 0;
        for(int i=0;i<wordDict.size();i++){
            maxLen = Math.max(maxLen,wordDict.get(i).length());
        }
        for(int i=1;i<=n;i++){
            dp[i] = dp[i - 1] + 1;
            for(int j=i-1;j>=Math.max(0,i-maxLen);j--){
                if(wordDict.contains(s.substring(j,i))){
                    dp[i]=Math.min(dp[i],dp[j]);
                }
                count++;
            }
        }
        return dp[n];
    }
}