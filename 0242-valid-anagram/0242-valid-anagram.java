class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        int s_map[] = new int[26];
        int t_map[] = new int[26];
        for(int i=0; i<s.length();i++){
            s_map[(s.charAt(i)-'a')]++;
            t_map[(t.charAt(i)-'a')]++;
        }
        
        for(int i=0; i<26;i++){
            if(s_map[i]!=t_map[i]){
                return false;
            }
        }
        return true;
    }
}