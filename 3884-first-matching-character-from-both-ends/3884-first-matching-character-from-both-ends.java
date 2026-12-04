class Solution {
    public int firstMatchingIndex(String s) {
        int end = s.length()-1;
        int mid = s.length()/2;
        for(int i=0;i<=mid;i++){
            if(s.charAt(i) == s.charAt(end-i)){
                return i;
            }
        }
        return -1;
    }
}