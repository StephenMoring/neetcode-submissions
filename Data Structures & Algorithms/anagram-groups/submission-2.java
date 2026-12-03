class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            int[] freq = new int[26];
            char[] chars = str.toCharArray();
            for(char c : chars ) {
                int letter = c - 'a';
                freq[letter]++;
            }
            String key = Arrays.toString(freq);
            List<String> val = map.getOrDefault(key, new ArrayList<>());
            val.add(str);
            map.put(key, val);
        }
        List<List<String>> ret = new ArrayList<>();
        map.values().forEach(v -> {
            ret.add(v);
        });
        return ret;
    }
}
