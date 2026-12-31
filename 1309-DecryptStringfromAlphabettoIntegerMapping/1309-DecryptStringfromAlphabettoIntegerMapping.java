// Last updated: 12/31/2026, 9:51:29 AM
1class Solution {
2    public String freqAlphabets(String s) {
3        
4        int n = s.length();
5        StringBuilder s1 = new StringBuilder();
6        for(int i=0;i<n;i++){
7            if(i+2<n && s.charAt(i+2)=='#'){
8                String s2 = s.substring(i,i+2);
9                int val = Integer.parseInt(s2);
10                s1.append((char)(val+96));
11                i=i+2;
12            }
13            else{
14                int val =s.charAt(i)-'0';
15                s1.append((char)(val +96));
16            }
17        }
18        return s1.toString();
19    }
20
21   
22    
23}