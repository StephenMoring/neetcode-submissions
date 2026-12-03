class Solution {
    public boolean isAnagram(String s, String t) {
        int[] sArr = new int[27];
        int[] tArr = new int[27];
        for (int i = 0; i < s.length(); i++) {
            sArr[s.charAt(i) - 96]++;
        }
        for (int i = 0; i < t.length(); i++) {
            tArr[t.charAt(i) - 96]++;
        }
        return Arrays.toString(sArr).equals(Arrays.toString(tArr));
    }
}
