class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> hash1 = new HashMap<>();
        Map<Character, Integer> hash2 = new HashMap<>();

        for(int i=0; i<s.length();i++){
            char c = s.charAt(i);
            hash1.put(c,hash1.getOrDefault(c,0)+1);

        }
        for(int i=0; i<t.length();i++){
            char c = t.charAt(i);
            hash2.put(c,hash2.getOrDefault(c,0)+1);

        }
        return hash1.equals(hash2);
    }
}
