class Solution {
    public int[] twoSum(int[] numbers, int target) {
         int i = 0;
         int j = numbers.length - 1;
         System.out.println(i + " - " + j);  
         while(i < numbers.length && j >= 0) {
            int sum = numbers[i] + numbers[j];
            if (sum == target) {
                return new int[]{i + 1, j + 1};
            }
            if (sum > target) {
                j--;
            } else {
                i++;
            }  
         }       

         return new int[]{0,0};
    }
}
