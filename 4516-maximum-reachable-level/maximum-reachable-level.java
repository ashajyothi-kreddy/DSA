class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int p = x;
        int s = 0;
        int cost=0;
        while (p < 100) {
            if(p<70){
                cost=fastRate;
            }
            if(p>=70){
                cost=slowRate;
            }
            if (s + cost > t) {
                break;
            }
            s += cost;
            p++;
        }

        return p;
    }
}