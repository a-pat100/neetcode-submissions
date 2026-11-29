class Solution {
    public String minWindow(String s, String t) {

        if(t.length() > s.length()) return "";

        int[] freqT = new int['z'-'A'+1];

        for(char c:t.toCharArray()){
            freqT[c-'A']++;
        }

        int[] freqS = new int['z'-'A'+1];
        int j = 0;
        int start = 0;
        int end = s.length();
        int i;
        int matched = 0;
        for (int k = 0; k < freqS.length; k++) {
            if(freqS[k] >= freqT[k]) matched++;
        }

        boolean ansPresent = false;
        for (i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            freqS[c-'A']++;
            if(freqS[c-'A'] == freqT[c-'A'])  matched++;

            while ( j<=i && freqS[s.charAt(j)-'A'] >  freqT[s.charAt(j)-'A']){
                freqS[s.charAt(j)-'A']--;
                j++;
            }



            if(matched=='z'-'A'+1 && i-j < end-start){
                start = j;
                end = i;
                ansPresent = true;
            }

        }

        if(!ansPresent) return "";
        else return s.substring(start,end+1);
    }
}
