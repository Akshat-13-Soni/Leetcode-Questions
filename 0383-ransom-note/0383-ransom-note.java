class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] count = new int[26];
        for (char ch : magazine.toCharArray()) {
            count[ch - 'a']++;              // ch - 'a' converts the letter to its index (0 to 25)
        }
        for (char ch : ransomNote.toCharArray()) {   //use one letter of magazine for each character of ransomNote
            count[ch - 'a']--;
            if (count[ch - 'a'] < 0) {         //magazine didn't have much of this letter
                return false;
            }
        }
        return true;            // every letter was available
    }
}