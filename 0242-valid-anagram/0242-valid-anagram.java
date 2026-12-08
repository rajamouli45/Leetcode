class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        int[] cou=new int[26];
        for(int i=0;i<s.length();i++){
            cou[s.charAt(i)-'a']++;
            cou[t.charAt(i)-'a']--;
        }        
        for(int c:cou)
            if (c!=0) return false;
        return true;
        
    }
}