class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] sArr = new int[27];
        int[] tArr = new int[27];
        for (int i = 0; i < s.length(); i++) {
            sArr[s.charAt(i) - 96]++;
            tArr[t.charAt(i) - 96]++;
        }
        return Arrays.toString(sArr).equals(Arrays.toString(tArr));
    }
}
