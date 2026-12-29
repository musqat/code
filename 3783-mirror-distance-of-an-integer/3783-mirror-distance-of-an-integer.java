class Solution {
    public int mirrorDistance(int n) {
        int m = mirror(n);
        return Math.abs(m - n);
    }

    private int mirror(int n) {
        int res = 0;
        while (n > 0) {
            res = res * 10 + n % 10;
            n = n / 10;
        }
        return res;
    }
}