class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> hashmap = new HashMap<>();
        for(int i = 0;i<nums.length;i++)
            hashmap.put(nums[i],i);

        for(int j = 0;j<nums.length;j++)
        {
            int diff = target - nums[j];
            if(hashmap.containsKey(diff) && j!=hashmap.get(diff))
            {
                return new int[]{j,hashmap.get(diff)};
            }

        }
        return new int[]{};
    }
}
