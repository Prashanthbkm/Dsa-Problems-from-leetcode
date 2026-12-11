class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words) {

        int[] freq = new int[26];
        String res = "";

        for (char c : licensePlate.toLowerCase().toCharArray())
            if (Character.isLetter(c))
                freq[c - 'a']++;

        for (String word : words) {

            int[] count = new int[26];

            for (char c : word.toLowerCase().toCharArray())
                count[c - 'a']++;

            boolean isValid = true;

            for (int i = 0; i < 26; i++)
                if (count[i] < freq[i]) {
                    isValid = false;
                    break;
                }

            if (isValid && (res.isEmpty() || word.length() < res.length()))
                res = word;

        }

        return res;
    }
}