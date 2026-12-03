class Solution {
    public int compress(char[] chars) {
        int count=0;
        final int size=chars.length;
        int k=0;
        for(int i=0;i<size;i++){
            count++;
            chars[k]=chars[i];
            String s="";
            int j=1;
            while(i<size-1 && chars[i+1]==chars[i]){
                j++;
                i++;
            }
            s=(j==1)?"":Integer.toString(j);
            int p=0;
                while(p<s.length()){
                    k++;
                    chars[k] =s.charAt(p);
                    count++;
                    p++;
                }
                k++;
            }
        return count;
    }
}