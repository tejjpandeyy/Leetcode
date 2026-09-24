class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character, Integer> hm1 = new HashMap<>();
        HashMap<Character, Integer> hm2 = new HashMap<>();
        for (char ch : ransomNote.toCharArray()) {
            hm1.put(ch, hm1.getOrDefault(ch, 0) + 1);

        }
        for (char ch : magazine.toCharArray()) {
            hm2.put(ch, hm2.getOrDefault(ch, 0) + 1);
        }
        for (char ch : hm1.keySet()) {
            if (!hm2.containsKey(ch) || hm1.get(ch) > hm2.get(ch)) {
                return false;
            }
        }

        return true;

    }
}