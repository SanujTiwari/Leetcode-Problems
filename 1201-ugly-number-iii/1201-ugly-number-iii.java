class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        // Use long to prevent integer overflow during LCM and mid calculations
        long low = 1;
        long high = 2_000_000_000L; // Result is guaranteed to be <= 2 * 10^9
        
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);
        
        while (low < high) {
            long mid = low + (high - low) / 2;
            
            // Inclusion-Exclusion Principle to count ugly numbers <= mid
            long count = (mid / a) + (mid / b) + (mid / c)
                       - (mid / ab) - (mid / bc) - (mid / ac)
                       + (mid / abc);
            
            if (count < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        
        return (int) low;
    }
    
    // Greatest Common Divisor using Euclidean algorithm
    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
    
    // Least Common Multiple
    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}