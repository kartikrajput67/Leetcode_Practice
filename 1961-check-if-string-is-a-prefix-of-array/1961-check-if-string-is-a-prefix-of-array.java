class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int idx = 0;//track s
        for(int i=0; i<n; i++){
            String str = words[i];
            if(str.length() > s.length()-idx) return false;
            for(int j=0; j<str.length(); j++){
                if(str.charAt(j) != s.charAt(idx)){
                    return false;
                }
                else{
                    idx++;
                    if(idx == s.length()) return true;
                }
            }
        }
        return false;
    }
}