class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> s1 = new HashMap<>();
        HashMap<Character,Integer> s2 = new HashMap<>();

        for(char c1:s.toCharArray())
            s1.merge(c1,1,Integer::sum);

        for(char c1:t.toCharArray())
            s2.merge(c1,1,Integer::sum);
        
        return s1.equals(s2);

    }
}
