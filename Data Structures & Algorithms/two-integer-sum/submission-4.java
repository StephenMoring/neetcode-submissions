class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
             map.put(nums[i], i);   
        } 

        for (int i = 0; i < nums.length; i++) {
            int other = target - nums[i];
            System.out.println(other);
            if (map.get(other) != null && map.get(other) != i) {
                return new int[]{i, map.get(target-nums[i])};
            }
        }
        return new int[]{ 0, 0};
    }
}
