class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int p = x;
        int s = 0;

        while (p < 100) {
            int cost = (p < 70) ? fastRate : slowRate;
            if (s + cost > t) {
                break;
            }
            s += cost;
            p++;
        }

        return p;
    }
}