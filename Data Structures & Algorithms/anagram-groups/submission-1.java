class Solution {

        public List<List<String>> groupAnagrams(String[] strs) {
            List<List<String>> ans =  new ArrayList<List<String>>();

            Comparator<String> comp = new Comparator<String>(){
                @Override
                public int compare(String str1, String str2){
                    if(str1.length()!=str2.length()) return Integer.compare(str1.length(),str2.length());
                    char[] arr1 = str1.toCharArray();
                    char[] arr2 = str2.toCharArray();
                    Arrays.sort(arr1);
                    String str1Sorted = new String(arr1);
                    Arrays.sort(arr2);
                    String str2Sorted = new String(arr2);
                    return str1Sorted.compareTo(str2Sorted);
                }
            };
            Arrays.sort(strs,comp);
            List<String> temp = new ArrayList<>();
            for (int i = 0; i < strs.length; i++) {
                if(i == 0 || !isAnagram(strs[i],strs[i-1])) {
                    temp = new ArrayList<>();
                    temp.add(strs[i]);
                    ans.add(temp);
                }
                else {
                    temp.add(strs[i]);
                }
            }
                return ans;
            }

        public boolean isAnagram(String str1, String str2){
            if(str1.length()!=str2.length()) return false;
            char[] arr1 = str1.toCharArray();
            char[] arr2 = str2.toCharArray();
            Arrays.sort(arr1);
            String str1Sorted = new String(arr1);
            Arrays.sort(arr2);
            String str2Sorted = new String(arr2);
            return str1Sorted.equals(str2Sorted);

        }


           
        }