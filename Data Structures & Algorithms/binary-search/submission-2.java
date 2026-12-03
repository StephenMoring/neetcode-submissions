class Solution {
    public int search(int[] nums, int target) {
        int ret = -1;
        int l = 0;
        int r = nums.length - 1;

        int mid = l + (r - l) / 2;
        while (l <= r) {
            System.out.println("searching l=" + l + " r=" + r + " mid=" + mid);
            if (nums[mid] == target) {
                ret = mid;
                break;
            }
            if (nums[mid] < target) {
                l = mid + 1;
            } else {
                r = mid -1;
            }
            mid = l + (r - l) / 2;           
        }

        return ret;
    }
}
