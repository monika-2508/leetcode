// Last updated: 12/30/2026, 10:10:07 PM
1class Solution {
2    public boolean halvesAreAlike(String s) {
3        String a = s.substring(0,s.length()/2);
4        String b = s.substring(a.length(),s.length());
5        return (vowels(a)==vowels(b));
6    }
7    int vowels(String s){
8        int count=0;
9        for(int i=0;i<s.length();i++){
10        if ("aeiouAEIOU".contains(String.valueOf(s.charAt(i)))){
11            count++;
12        }
13        }
14        return count;
15    }
16}