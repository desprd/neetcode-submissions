class Solution {

    private List<Integer> wordCounter = new ArrayList<>();

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str: strs) {
            wordCounter.add(str.length());
            sb.append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        int pointer = 0;
        List<String> decoded = new ArrayList<>();
        for(int length: wordCounter) {
            decoded.add(str.substring(pointer, pointer + length));
            pointer += length;
        }
        return decoded;
    }
}
