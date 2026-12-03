class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> ret = new ArrayList<>();
        for (int i = 0; i < str.length(); i++) {
            StringBuilder sb = new StringBuilder();
            while(str.charAt(i) != '#') {
                sb.append(str.charAt(i++));
            }
            int strLength = Integer.parseInt(sb.toString());
            i++;
            String curr = str.substring(i, i + strLength);
            ret.add(curr);
            i += strLength - 1;
        }

        return ret;
    }
}
