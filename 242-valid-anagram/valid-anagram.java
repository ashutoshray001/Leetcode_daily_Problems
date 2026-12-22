class Solution {
    public boolean isAnagram(String s, String t) {
        char ch1 [] = s.toCharArray();
        char ch2 [] = t.toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        if(s.length() != t.length()) return false;
        int i=0,j=0;
        while( i<s.length() && j < t.length()){
            if(ch1[i] != ch2[j]) return false;
            i++;
            j++;
        }
        return true;
    }
}