class Solution {
    public int characterReplacement(String s, int k) {

        int[] freqOfWindow = new int[26];
        char[] chars = s.toCharArray();

        int i = 0;
        int j = 0;
        freqOfWindow[chars[i]-'A']++;
        int ans = 1;

        while (j < s.length()-1){
            //shift right end of window 1 step righter
            j++;
            freqOfWindow[chars[j]-'A']++;
            //get max freq element
            while (j-i+1 - freqOfWindow[getMostFrequentElement(freqOfWindow)-'A'] > k){
                char charReduced = chars[i];
                freqOfWindow[charReduced-'A']--;
                i++;
            }

            ans = Math.max(ans,j-i+1);

        }
        return  ans;


    }

    public char getMostFrequentElement(int[] arr){
        int maxIndex = 0;
        for (int i = 0; i < 26; i++) {
            if(arr[i] > arr[maxIndex]) maxIndex = i;
        }
        return (char) ('A' + maxIndex);
    }
}
