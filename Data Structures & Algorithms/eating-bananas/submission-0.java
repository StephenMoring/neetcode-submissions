class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = Arrays.stream(piles).max().getAsInt();
        int min = 1;
        int ret = max;

        while ( min <= max) {
            int mid = (max + min) / 2;
            int count = 0;
            for (int i = 0; i < piles.length; i++) {
                count += Math.ceil((double) piles[i] / mid);
            }
            if (count <= h) {
                ret = mid;
                max = mid - 1;
            } else {
                min = mid + 1;
            }
        }
        return ret;
    }
}
