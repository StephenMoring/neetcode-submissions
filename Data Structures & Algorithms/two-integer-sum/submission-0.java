class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        int i;
        for(i = 0; i < nums.length; i++){
            int remainder = target - nums[i];
            System.out.println(remainder);
            if (map.containsKey(remainder)){
                return new int[]{map.get(remainder), i};
            }
            map.put(nums[i], i);
        }
        return new int[2];
    }
}
