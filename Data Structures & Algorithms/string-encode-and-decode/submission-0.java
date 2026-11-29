class Solution {

        public String encode(List<String> strs) {
            //encode first string length
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<strs.size();i++) {
                sb.append(strs.get(i).length());
                sb.append("|");
                sb.append(strs.get(i));
            }
            return sb.toString();
        }

        public List<String> decode(String str) {
            List<String> ans = new ArrayList<String>();
            int i = 0;//i always st start of number
            while(i < str.length()) {
                int start = i;
                int end = i;
                while(end < str.length() && str.charAt(end) != '|') {
                    end++;
                }
                int len = Integer.parseInt(str.substring(start, end));
                String s = str.substring(end+1,end+len+1);
                i = end+ len+1;
                ans.add(s);
            }
            return ans;
        }
    }
