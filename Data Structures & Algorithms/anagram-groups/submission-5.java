class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       Map<String, List<String>> map = new HashMap<>();
       List<List<String>> ret = new ArrayList<>();


       for(String s : strs) {
        int[] charMap = new int[27];
        for (int i = 0; i < s.length(); i++) {
            charMap[s.charAt(i) - 'a']++;
        }
        List<String> curr = map.getOrDefault(Arrays.toString(charMap), new ArrayList<String>());
        curr.add(s);
        map.put(Arrays.toString(charMap), curr);
       }
       for (List<String> list : map.values()) {
        ret.add(list);
       }
       return ret;
    }
}
