// Last updated: 12/30/2026, 10:47:20 PM
1class Solution {
2    public int numOfStrings(String[] patterns, String word) {
3        int count=0;
4        for(int i=0;i<patterns.length;i++){
5            if(word.contains(patterns[i])){
6                count++;
7            }
8
9        }
10        return count;
11
12    }
13}