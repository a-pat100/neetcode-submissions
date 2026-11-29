class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<String,List<String>>();
        for(String str:strs){
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String absString = new String(arr);
            if(map.containsKey(absString)){
                List<String> list = map.get(absString);
                list.add(str);
            }
            else{
                List<String> list = new ArrayList<String>();
                list.add(str);
                map.put(absString,list);
            }
        }
        List<List<String>> ans = new ArrayList<List<String>>();
        for(List<String> list:map.values()){
            ans.add(list);
        }
        return ans;
        
    }
}
