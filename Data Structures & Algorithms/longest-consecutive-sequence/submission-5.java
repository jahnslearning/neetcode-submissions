class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0) return 0;
        int resultCount = Integer.MIN_VALUE;
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums)
            set.add(num);

        for(int num : set)
        {
            if (!set.contains(num - 1))
            {
                int longest = 1;
                int nextNum = num+1;
                while(set.contains(nextNum))
                {
                    longest++;
                    nextNum++;
                    
                }
                if(longest>resultCount)
                    resultCount = longest;
            }      
        }
        return resultCount;

        
    }
}
