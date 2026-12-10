class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> present = new HashSet<>();
        for(int n:nums)
        {
            if(!present.add(n))
                return true;
        }
        return false;
    }
}