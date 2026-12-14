class Solution {
    public int firstUniqChar(String s) {
        int n=s.length();
        int[] cou=new int[26];
        for(int i=0;i<n;i++){
            cou[s.charAt(i)-'a']++;
        }
        int j=Integer.MAX_VALUE;
        for(int k=0;k<n;k++){
            if(cou[s.charAt(k)-'a']==1) {
                if(k<j) j=k;
            }
        }
        if(j==Integer.MAX_VALUE) return -1;
        return j;
    }
}