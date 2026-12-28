class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        char[] c1 = s.toCharArray();
        char[] c2 = t.toCharArray();

        for(int i = 0; i<c1.length; i++){
            map1.put(c1[i], map1.getOrDefault(c1[i],0)+1);
            map2.put(c2[i], map2.getOrDefault(c2[i],0)+1);
        }

        for(Map.Entry<Character, Integer> entry: map1.entrySet()){
            if(!entry.getValue().equals(map2.get(entry.getKey()))) return false;
        }
        return true;
    }
}