
class Solution {
    public int minTimeToType(String word) {
        int ans = 0;
        int r = 0;
        for(int i = 0; i < word.length(); i++) {
            int d = word.charAt(i) - 'a';

            int diff = Math.abs(r - d);

            ans = ans + Math.min(diff, 26 - diff) + 1;
            r = d;
        }
        return ans;
    }
}
