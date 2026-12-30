// Last updated: 12/30/2026, 9:43:40 PM
1class Solution {
2    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
3        String w1 = String.join("",word1);
4        String w2 = String.join("",word2);
5        return (w1.equals(w2));
6    }
7}