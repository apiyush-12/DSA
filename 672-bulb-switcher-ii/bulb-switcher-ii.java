class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> states = new HashSet<>();
        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);
            if (count > presses) {
                continue;
            }
            if ((presses - count) % 2 != 0) {
                continue;
            }
            int state = 0;
            for (int i = 0; i < Math.min(n, 6); i++) {
                int bulb = i + 1;
                boolean on = true;
                // Button 1: Flip all bulbs
                if ((mask & 1) != 0) {
                    on = !on;
                }
                // Button 2: Flip even bulbs
                if ((mask & 2) != 0 && bulb % 2 == 0) {
                    on = !on;
                }
                // Button 3: Flip odd bulbs
                if ((mask & 4) != 0 && bulb % 2 == 1) {
                    on = !on;
                }
                // Button 4: Flip bulbs at positions 1, 4, 7...
                if ((mask & 8) != 0 && bulb % 3 == 1) {
                    on = !on;
                }
                if (on) {
                    state |= (1 << i);
                }
            }
            states.add(state);
        }
        return states.size();
    }
}