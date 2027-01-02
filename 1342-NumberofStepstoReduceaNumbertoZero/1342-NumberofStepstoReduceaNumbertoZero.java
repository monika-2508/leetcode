// Last updated: 1/2/2027, 1:12:03 PM
1class Solution {
2    public int numberOfSteps(int num) {
3        int ans = helper(num);
4        return ans;
5    }
6    int helper(int n){
7        return count(n,0);
8    }
9    int count(int n,int c){
10        if(n == 0) {
11            return c;
12        }
13        if(n%2==0){
14             return count(n/2,c+1);
15        }
16        else{
17        return count(n-1, c+1);   
18        }  
19
20    }
21}