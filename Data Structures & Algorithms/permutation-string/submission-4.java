class Solution {
    public static boolean checkInclusion(String s1, String s2) {
        // permutation of s1 is there in s2 or not

        //analysis - s1

        if(s1.length() > s2.length()) return  false;

        int[] freqS1 = new int[26];

        for(char c:s1.toCharArray()){
            freqS1[c-'a']++;
        }

        int[] freqS2 = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            char c = s2.charAt(i);
            freqS2[c-'a']++;
        }

        int matches  = 0;

        for (int i = 0; i < 26; i++) {
            if(freqS1[i] == freqS2[i]) matches++;
        }

        if(matches==26) return  true;

        int j = 0;
        for (int i = s1.length(); i < s2.length(); i++) {
            //add int at i
            char c = s2.charAt(i);
            freqS2[c-'a']++;
            if(freqS2[c-'a'] == freqS1[c-'a']+1) matches--;
            else if(freqS2[c-'a'] == freqS1[c-'a']) matches++;
            //remove int at j if needed
            if(i-j+1 > s1.length()){
                char c2 = s2.charAt(j);
                freqS2[c2-'a']--;
                if(freqS2[c2-'a'] == freqS1[c2-'a']-1) matches--;
                 else if (freqS2[c2-'a'] == freqS1[c2-'a']) matches++;
                j++;
            }

            if(matches==26) return  true;

        }
        return false;
    }
        
}
