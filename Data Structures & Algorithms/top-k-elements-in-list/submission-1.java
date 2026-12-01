class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        java.util.HashMap<Integer, Integer> map =
            new java.util.HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        java.util.List<java.util.Map.Entry<Integer, Integer>> list =
            new java.util.ArrayList<>(map.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = list.get(i).getKey();
        }

        return result;
    }
}