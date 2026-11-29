class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> grouper = new HashMap<>();
        for(String str: strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String index = new String(chars);
            if(grouper.containsKey(index)) {
                grouper.get(index).add(str);
            } else {
                grouper.put(index, new ArrayList<>(List.of(str)));
            }
        }
        return new ArrayList<>(grouper.values());
    }
}
