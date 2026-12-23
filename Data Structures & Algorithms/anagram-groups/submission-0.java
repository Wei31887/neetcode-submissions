class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> resp = new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            String str = strs[i];
            char[] keyChar = str.toCharArray();
            Arrays.sort(keyChar);
            String key = new String(keyChar);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
