class Solution {
    public boolean checkInclusion(String s1, String s2) {
        // permutation of s1 is there in s2 or not

        //analysis - s1

        int[] freqS1 = new int[26];

        for(char c:s1.toCharArray()){
            freqS1[c-'a']++;
        }

        int[] freqS2 = new int[26];

        int j = 0;
        for (int i = 0; i < s2.length(); i++) {
            //add int at i
            char c = s2.charAt(i);
            freqS2[c-'a']++;
            //remove int at j if needed
            if(i-j+1 > s1.length()){
                char c2 = s2.charAt(j);
                freqS2[c2-'a']--;
                j++;
            }
            //do frequencies comparison
            boolean flag = true;
            for (int k = 0; k < 26; k++) {
                flag = flag && (freqS1[k] == freqS2[k]) ;
            }
            if (flag) return flag;
        }
        return false;
    }
}
