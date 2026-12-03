class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int minRow = 0;
        for (int i = 0; i < matrix.length; i++) {
            int firstElement = matrix[i][0];
            if (target > firstElement) {
                if (target <= matrix[i][matrix[i].length -1]) {
                    int[] chosenRow = matrix[i];
                    for ( int k = 0; k < chosenRow.length; k++) {
                        if (chosenRow[k] == target) return true;
                    }
                }
                continue;
            } else if (target < firstElement && i > 0) {
                int[] chosenRow = matrix[i-1];
                for ( int k = 0; k < chosenRow.length; k++) {
                    if (chosenRow[k] == target) return true;
                }
            } else if (target == firstElement) {
                return true;
            }
        }
        return false;
    }
}
