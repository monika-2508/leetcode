// Last updated: 12/30/2026, 9:31:23 PM
1class Solution {
2    public String sortSentence(String s) {
3
4        String[] word = s.split(" ");
5        String[] w = new String[word.length];
6
7        for(int i = 0; i < word.length; i++) {
8
9            int index = word[i].charAt(word[i].length() - 1) - '0';
10
11            String actualWord = word[i].substring(0, word[i].length() - 1);
12
13            w[index - 1] = actualWord;
14        }
15
16        return String.join(" ", w);
17    }
18}