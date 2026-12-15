class Solution {
    public int maxArea(int[] heights) 
    {
        int left = 0; 
        int right = heights.length-1;
        int maxArea = Integer.MIN_VALUE; 

        while(left<right)
        {
            int diff = Math.abs(right - left);
            int tallest = Math.max(heights[right], heights[left]);
            int smallest = Math.min(heights[right], heights[left]);
            int area = smallest * diff; //7
            if(area > maxArea)
                maxArea = area; //7

            if(tallest == heights[right])
                left++;
            else
                right--;
            
        }
        return maxArea;
        
    }
}
