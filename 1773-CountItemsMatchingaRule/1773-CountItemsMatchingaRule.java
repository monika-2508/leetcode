// Last updated: 12/30/2026, 7:41:23 PM
1class Solution {
2    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) 
3    {
4        int index = 0;
5       if(ruleKey.equals("type")){
6          index = 0;
7       }
8       else if (ruleKey.equals("color")){
9        index = 1;
10       }
11       else {
12        index = 2;
13       }
14       int count = 0;
15       for(int i=0;i<items.size();i++){
16        
17            if(items.get(i).get(index).equals(ruleValue)){
18                count ++;
19            }
20        }
21       
22       return count;
23    
24    }   
25}