class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> difference = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (difference.containsKey(complement)) {
                return new int[]{difference.get(complement), i};
            }

            difference.put(nums[i], i);
        }

        return new int[]{};
    }
}
