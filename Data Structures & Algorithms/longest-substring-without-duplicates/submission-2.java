class Solution {
        public int lengthOfLongestSubstring(String s) {
            int max = 0;
            HashMap<Character, Integer> lastSeen = new HashMap<>();
            int start = 0;
            for(int i = 0; i < s.length(); i++) {
                if(lastSeen.containsKey(s.charAt(i))) {
                    start = Math.max(start, lastSeen.get(s.charAt(i))+1);
                    
                }
                max = Math.max(max, i-start+1);
                lastSeen.put(s.charAt(i), i);
            }
            
            return max;
        }
    }