// Last updated: 12/30/2026, 7:17:41 PM
1class Solution {
2    public String interpret(String command) {
3        command = command.replace("()","o");
4        
5        String s = "";
6        for(int i=0; i<command.length();i++){
7            char c = command.charAt(i);
8            
9         
10                if(c=='(' || c==')'){
11                    continue;
12                }
13                else{
14                    s+=c;
15                }
16            
17        }
18
19        return s; 
20    }
21}