// Last updated: 12/31/2026, 11:21:54 AM
1class Solution {
2    public String reverseWords(String s) {
3
4        String[] word = s.split(" ");
5        StringBuilder result = new StringBuilder();
6
7        for (int i = 0; i < word.length; i++) {
8
9            String w = word[i];
10
11            for (int j = w.length() - 1; j >= 0; j--) {
12                result.append(w.charAt(j));
13            }
14
15            if (i < word.length - 1) {
16                result.append(" ");
17            }
18        }
19
20        return result.toString();
21    }
22}