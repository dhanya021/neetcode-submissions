class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> numbers = new HashSet<>();
        for(int i : nums){
            numbers.add(i);
        }
        int count = numbers.size();
        if(count == nums.length){
            return false;
        }
        return true;
    }
}