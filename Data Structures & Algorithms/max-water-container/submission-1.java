class Solution {
    public int maxArea(int[] heights) {

        int area = 0;
        int left = 0;
        int right = heights.length - 1;
        while (left < right) {
            int x = right - left;
            int y = heights[left] < heights[right] ? heights[left] : heights[right];
            int currArea = x * y;
            if (currArea > area) area = currArea;
            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return area;
    }
}

