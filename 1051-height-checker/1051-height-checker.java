class Solution {
    public int heightChecker(int[] heights) {
        int[] expect = heights.clone();
        Arrays.sort(expect);
        int count=0;
        for(int i=0;i<heights.length;i++)
        {
            if(expect[i]!=heights[i])
            {
                count++;
            }
        }
        return count;
    }
}