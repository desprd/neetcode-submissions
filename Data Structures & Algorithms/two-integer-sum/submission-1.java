class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] result = new int[2];
        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for(int i = 0; i < nums.length; i++) {
            int rest = target - nums[i];
            if(map.containsKey(rest) && map.get(rest) != i) {
                if(map.get(rest) > i) {
                    result[0] =  i;
                    result[1] = map.get(rest);
                } else {
                    result[0] = map.get(rest);
                    result[1] =  i;
                }
                break;
            }
        }
        return result;
    }
}
