class Solution {
    public int findShortestSubArray(int[] nums) {

        Map<Integer, Integer> freq = new HashMap<>();
        Map<Integer, Integer> first = new HashMap<>();
        Map<Integer, Integer> last = new HashMap<>();

        int maxFreq = 0;

        for (int i = 0; i < nums.length; i++) {

            int num = nums[i];

            freq.put(num, freq.getOrDefault(num, 0) + 1);

            first.putIfAbsent(num, i);
            last.put(num, i);

            maxFreq = Math.max(maxFreq, freq.get(num));
        }

        int ans = nums.length;

        for (int num : freq.keySet()) {

            if (freq.get(num) == maxFreq) {

                int len = last.get(num) - first.get(num) + 1;

                ans = Math.min(ans, len);
            }
        }

        return ans;
    }
}