class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> freq = new HashMap<>();

        // Step 1: Count frequency
        for(int i = 0; i < nums.length; i++){
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }

        // Step 2: Convert keys to list
        List<Integer> list = new ArrayList<>(freq.keySet());

        // Step 3: Sort based on frequency (descending)
        Collections.sort(list, (a, b) -> freq.get(b) - freq.get(a));

        // Step 4: Take top k elements
        int[] result = new int[k];
        for(int i = 0; i < k; i++){
            result[i] = list.get(i);
        }

        return result;
    }
}