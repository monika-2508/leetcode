// Last updated: 12/30/2026, 7:09:07 PM
1class Solution {
2    public String interpret(String command) {
3        String s = "";
4        for(int i=0; i<command.length();i++){
5            char c = command.charAt(i);
6            if(c == '(' && command.charAt(i+1)==')'){
7                s+="o";
8            }
9            else{
10                if(c=='(' || c==')'){
11                    continue;
12                }
13                else{
14                    s+=c;
15                }
16            }
17        }
18
19        return s; 
20    }
21}