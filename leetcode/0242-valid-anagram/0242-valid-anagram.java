class Solution {
    public boolean isAnagram(String s, String t) {
       if(s.length() != t.length()) {
        return false;
       }
       Map<Character, Integer> counts = new HashMap<>();
       for(int i = 0; i < s.length(); i++) {
        char cs = s.charAt(i);
        char ct = t.charAt(i);
        counts.put(cs, counts.getOrDefault(cs, 0) + 1);
        counts.put(ct, counts.getOrDefault(ct, 0) - 1);
       }
       for(int count : counts.values()) {
        if(count != 0) {
            return false;
        }
       }
       return true; 
    }
}