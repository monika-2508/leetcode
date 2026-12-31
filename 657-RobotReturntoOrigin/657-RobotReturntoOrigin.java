// Last updated: 12/31/2026, 10:24:41 AM
class Solution {
    public boolean judgeCircle(String moves) {
        int x = 0, y = 0;  

        for (char c : moves.toCharArray()) {
            switch (c) {
                case 'U': y += 1; break;
                case 'D': y -= 1; break;
                case 'L': x -= 1; break;
                case 'R': x += 1; break;
            }
        }

        if (x == 0 && y == 0) {
            return true;
        } else {
            return false;
        }
    }
}