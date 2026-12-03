class Solution {
    public int[] productExceptSelf(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] arr = new int[nums.length];

        int totalProduct = 1, zeroCount = 0;;
        for ( int i = 0; i < nums.length; i++ ) {
            if (nums[i] == 0) {
                zeroCount++;
                continue;
            }

            totalProduct *= nums[i];
        }

        if (zeroCount > 1) return new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (zeroCount > 0 ) {
                arr[i] = (nums[i] == 0 ) ? totalProduct : 0;
            } else {
                arr[i] = totalProduct / nums[i];
            }
        }
        return arr;
    }
}  
