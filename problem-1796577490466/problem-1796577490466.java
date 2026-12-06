// Last updated: 12/6/2026, 10:48:10 PM
1class Solution {
2    public int maximumWealth(int[][] accounts) {
3        int max=0;
4       for (int i=0;i<accounts.length;i++) {
5            int add=0;
6           for(int j=0;j<accounts[i].length;j++){
7             add=accounts[i][j]+add;
8             if (add>max){
9                max = add;
10             }
11           }
12       }
13       return max;
14    }
15}