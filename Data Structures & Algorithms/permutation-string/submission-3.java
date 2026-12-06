class Solution {
    public boolean checkInclusion(String s1, String s2) {
        // return true if s2 contains an anagram/permutation of s1
        int window = s1.length() - 1;

        int l = 0;
        char[] s1Chars = s1.toCharArray();
        Arrays.sort(s1Chars);
        String s1Sorted = new String(s1Chars);
        for(int r = window; r < s2.length(); r++) {
            char[] subby = s2.substring(l, r + 1).toCharArray();
            Arrays.sort(subby);
            String subbyString = new String(subby);
            if (s1Sorted.equals(subbyString)) {
                return true;
            }
            l++;
        }


        return false;
    }
}
