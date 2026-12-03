class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
         Map<String, List<String>> map = new HashMap<>();

         for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);

            if (map.containsKey(sorted)) {
                List<String> currArr = map.get(sorted);
                currArr.add(str);
            } else {
                List<String> list = new ArrayList<>();
                list.add(str);
                map.put(sorted, list);
            }
         }

         List<List<String>> list = new ArrayList<>();
         map.values().forEach(value -> {
            list.add(value);
         });

         return list;
    }
}
