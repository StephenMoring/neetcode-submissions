class Solution {
    public boolean isPalindrome(String s) {
        char[] arr = s.toCharArray();
        int i = 0;
        int j = arr.length -1;
        while (i < j) {
            char char1 = Character.toLowerCase(arr[i]);
            char char2 = Character.toLowerCase(arr[j]);   
            if (!Character.isLetterOrDigit(char1)) {
                i++;
                continue;
            }
            if (!Character.isLetterOrDigit(char2)) {
                j--;
                continue;
            }
            if (char1 != char2) return false;
            i++;
            j--;
        }
        return true;
    }
}
