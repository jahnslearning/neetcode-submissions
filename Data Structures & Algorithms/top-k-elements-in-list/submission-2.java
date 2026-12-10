class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] result = new int[k];
        if(k<=0) return result;

        result = Arrays.stream(nums)
        .boxed()
            .collect(Collectors.groupingBy(n -> n,Collectors.counting()))
            .entrySet().stream()
        .sorted(Map.Entry.<Integer,Long>comparingByValue().reversed())
            .limit(k)
            .mapToInt(Map.Entry::getKey)
            .toArray();

            return result;
    }
}
