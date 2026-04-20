class Solution {
    public boolean isAnagram(String s, String t) {
            if(s.length() != t.length() ) return false;

            for(int i =0;i<s.length();i++){
                char c = s.charAt(i);
                int j = t.indexOf(c);
                if(j<0) return false;
                t = t.substring(0,j)+t.substring(j+1, t.length());
            }
            if(t.length() != 0) return false;

        return true;
    }
}
