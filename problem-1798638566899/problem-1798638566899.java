// Last updated: 12/30/2026, 7:19:26 PM
1class Solution {
2    public String interpret(String command) {
3        command = command.replace("()","o");
4        command = command.replace("(","");
5        command = command.replace(")","");
6        
7        return command; 
8    }
9}