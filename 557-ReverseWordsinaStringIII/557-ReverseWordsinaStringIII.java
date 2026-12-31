// Last updated: 12/31/2026, 10:44:25 AM
1class Solution {
2    public String reverseWords(String s) {
3        String[] word = s.split(" ");
4        String[] s1=new String[word.length];
5        for(int i=0;i<word.length;i++){
6            String w = word[i];
7            s1[i]="";
8            for(int j=w.length()-1;j>=0;j--){
9                s1[i]+=w.charAt(j);
10            }
11        }
12        return String.join(" ",s1);
13    }
14}