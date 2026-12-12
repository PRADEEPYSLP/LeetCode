class Solution {
    public long maxProduct(int[] nums) {
        long f=0;
        long s=0;
        for(int num:nums)
        {
            long v=Math.abs((long)num);
            if(v>=f)
            {
                s=f;
                f=v;
            }
            else if(v>s)
            {
                s=v;
            }
        }
        return 100000L*f*s;
    }
}