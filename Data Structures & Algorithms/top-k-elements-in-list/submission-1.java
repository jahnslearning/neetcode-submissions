class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> numsMap = new HashMap<>();

        for(int n:nums)
            numsMap.put(n,numsMap.getOrDefault(n,0)+1);

        List<Map.Entry<Integer,Integer>> result = new ArrayList<>(numsMap.entrySet());
        result.sort((a,b)-> Integer.compare(b.getValue(), a.getValue()));

        int[] arr = new int[k];
        for(int i=0;i<k;i++)
            arr[i]=((result.get(i)).getKey());
        return arr;
        
    }
}
