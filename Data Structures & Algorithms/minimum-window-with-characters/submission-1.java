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
        boolean ansPresent = false;
        for (i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            freqS[c-'A']++;

            while ( j<=i && freqS[s.charAt(j)-'A'] >  freqT[s.charAt(j)-'A']){
                freqS[s.charAt(j)-'A']--;
                j++;
            }

            boolean flag = true;
            for (int k = 0; k < 'z'-'A'+1; k++) {
                flag = flag && (freqS[k] >= freqT[k]);
            }
            if(flag && i-j < end-start){
                start = j;
                end = i;
                ansPresent = true;
            }

        }

        if(!ansPresent) return "";
        else return s.substring(start,end+1);
    }
}
