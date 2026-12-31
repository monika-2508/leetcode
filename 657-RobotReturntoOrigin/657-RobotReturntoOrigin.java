// Last updated: 12/31/2026, 10:15:48 AM
1class Solution {
2    public boolean judgeCircle(String moves) {
3        int x=0;
4        int y=0;
5        for(int i=0;i<moves.length();i++){
6            char ch = moves.charAt(i);
7            if(ch=='R') x++;
8            else if(ch=='L')x--;
9            if(ch=='U') y++;
10            else if(ch=='D') y--;
11        }
12        if(x==0 && y==0){
13            return true;
14        }
15        return false;
16        
17    }
18}