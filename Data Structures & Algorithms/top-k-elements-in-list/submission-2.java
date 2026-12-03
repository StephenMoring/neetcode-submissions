class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            if (map.containsKey(num)) {
                int curr = map.get(num);
                map.put(num, curr + 1);
            } else {
                map.put(num, 1);
            }
        }

        int[] ret = new int[k];
        for (int i = 0; i < k; i++) {
            int[] highest = new int[1];
            int[] keyOfHighest = new int[1];
            highest[0] = 0;
            map.forEach((key, value) -> {
                if (value >= highest[0]) {
                    highest[0] = value;
                    keyOfHighest[0] = key;
                }
            });
            ret[i] = keyOfHighest[0];
            map.remove(keyOfHighest[0]);
        }
        return ret;
    }
}
