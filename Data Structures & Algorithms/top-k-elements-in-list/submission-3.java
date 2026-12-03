class Solution {
    public int[] topKFrequent(int[] nums, int k) {
         Map<Integer, Integer> map = new HashMap<>();
         for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
         } 

         int[] ret = new int[k];
         for (int i = 0; i < k; i++) {
            int[] max = new int[1];
            int[] maxKey = new int[1];
            map.forEach((key, value) -> {
                if (value > max[0]) {
                    max[0] = value;
                    maxKey[0] = key;
                }

            });
            ret[i] = maxKey[0];
            map.remove(maxKey[0]);
         }          
         return ret;
    }
}
