// Last updated: 12/30/2026, 6:17:41 PM
1class Solution {
2    public String defangIPaddr(String address) {
3        String ip = "";
4        for(int i=0; i < address.length(); i++){
5            char a = address.charAt(i);
6            if( a == '.'){
7                ip+=('[');
8                ip+=('.');
9                ip+=(']');
10            }
11            else{
12                ip+=(a);
13            }
14        }
15        return ip;
16    }
17}