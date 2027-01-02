class Solution {
    public int secondHighest(String s) {
        int large=-1;
        int second=-1;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                int d=ch-'0';
                if(d>large)
                {
                    second=large;
                    large=d;
                }
                else if(d<large&&d>second)
                {
                    second=d;
                }
            }
        }
        return second;
    }
}