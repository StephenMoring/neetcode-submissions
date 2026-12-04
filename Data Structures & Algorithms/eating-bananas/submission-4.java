class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // find max 
        int max = 0;
        for (int count : piles) {
            if (count > max) max = count;
        }

        int l = 1, r = max;

        long speed = 0;
        int lowestEatingSpeed = 1;
        while(l <=r ){
            int mid = l + (r - l) / 2;
            speed = 0;
            System.out.println(String.format("checking with l=%d, r=%d, mid=%d", l, r, mid));
            for (int pile : piles) {
                speed += (pile + mid -1) / mid;
            }
            System.out.println("Speed of banana eating = " + speed);
            if (speed <= h) {
                lowestEatingSpeed = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return lowestEatingSpeed;
    }
}
