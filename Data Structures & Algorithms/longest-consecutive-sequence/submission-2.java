class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int l=nums.length;
        if(l<=1)
        {
            return l;
        }
        int[] d=new int[l];
        d[0]=1;
        int mx=Integer.MIN_VALUE;
        for(int i=1;i<l;i++)
        {
            if(nums[i]==nums[i-1])
            {
                d[i]=d[i-1];
            }
            else if(nums[i]==nums[i-1]+1)
            {
                d[i]=d[i-1]+1;
            }
            else
            {
                d[i]=1;
            }
            mx=Math.max(mx,d[i]);
        }
        return mx;

    }
    
}
