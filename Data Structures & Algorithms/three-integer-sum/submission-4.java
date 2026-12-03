class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // for each number look at all the ones to the right
        // sliding window to find the 2 missing for a triplet    
        Set<List<Integer>> ret = new HashSet<>();

        // sort
        Arrays.sort(nums);

        // iterate through each number
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i-1]) continue;

            int l = i + 1;
            int r = nums.length - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];

                if (sum == 0) { 
                    ret.add(List.of(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                } else if (sum > 0) {
                    r--;
                } else if (sum < 0) {
                    l++;
                }
            }
        }

        return new ArrayList<>(ret);
    }
}
