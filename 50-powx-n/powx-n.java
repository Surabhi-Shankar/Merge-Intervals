class Solution {
    public double myPow(double x, int n) {
        long exp = n;
        boolean reciprocal = false;

        if (exp < 0) {
            reciprocal = true;
            exp = -exp;
        }

        double ans = 1.0;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                ans *= x;
            }
            x *= x;
            exp >>= 1;
        }

        return reciprocal ? (1.0 / ans) : ans;
    }
}