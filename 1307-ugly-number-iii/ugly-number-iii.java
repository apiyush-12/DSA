class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2000000000L;
        // Step 1: Calculate LCM of every pair
        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmAC = lcm(a, c);
        // Step 2: Calculate LCM of all three numbers
        long lcmABC = lcm(lcmAB, c);
        // Step 3: Binary Search on Answer
        while (low < high) {
            long mid = low + (high - low) / 2;
            // Step 4: Count numbers divisible by a, b, or c
            long count = mid / a + mid / b + mid / c
                       - mid / lcmAB
                       - mid / lcmBC
                       - mid / lcmAC
                       + mid / lcmABC;
            // Step 5: Check whether at least n ugly numbers exist
            if (count < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return (int) low;
    }
    // Calculate GCD using Euclidean Algorithm
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    // Calculate LCM using GCD
    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}