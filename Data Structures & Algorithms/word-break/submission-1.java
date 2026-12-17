class Solution {
    class PrefixTree {
        class TrieNode{
            boolean isEndOfWord;
            TrieNode children[];

            TrieNode() {
                children = new TrieNode[26];
            }

            TrieNode(boolean isEndOfWord) {
                this.isEndOfWord = isEndOfWord;
                children = new TrieNode[26];
            }
        }

        TrieNode root;

        public PrefixTree() {
            this.root = new TrieNode(false);
            
        }

        public void insert(String word) {

            TrieNode node = this.root;
            for(char c:word.toCharArray()){
                if(node.children[c-'a'] == null){
                    node.children[c-'a'] = new TrieNode();
                }
                node = node.children[c-'a'];
            }
            node.isEndOfWord = true;

        }

        public boolean search(String word) {
            TrieNode node = this.root;
            for(char c:word.toCharArray()){
                if(node.children[c-'a'] == null){
                    return false;
                }
                node = node.children[c-'a'];
            }
            return        node.isEndOfWord;
        }
        
        //returns all end indexes of possible words starting with start index
        public List<Integer> continousSearch(char[] arr,int start) {
            TrieNode node = this.root;
            List<Integer> ans = new ArrayList<Integer>();
            for(int i = start ; i < arr.length ; i++){
                char c = arr[i];
                if(node.children[c-'a'] == null){
                     break;
                 }
                node = node.children[c-'a'];
                if (node.isEndOfWord) ans.add(i);
            }
            return ans;
        }

        public boolean startsWith(String prefix) {
            TrieNode node = this.root;
            for(char c:prefix.toCharArray()){
                if(node.children[c-'a'] == null){
                    return false;
                }
                node = node.children[c-'a'];
            }
            return true;
        }
    }

    PrefixTree trie;
    int[] dp;

    public boolean wordBreak(String s, List<String> wordDict) {
        trie = new PrefixTree();
        
        for(String word:wordDict){
            trie.insert(word);
        }
        char[] arr = s.toCharArray();
        dp = new int[arr.length + 1];
        dp[arr.length] = 1;
        return wordBreak(arr, 0);
    }

    public boolean wordBreak(char[] arr, int start) {
        if(dp[start] != 0){
            return dp[start] == 1;
        }
        if(start == arr.length) return true;
        List<Integer> endIndexes = trie.continousSearch(arr,start);
        Collections.sort(endIndexes,(a,b)-> (b-a));
        boolean responseHypothesis = false;

        for(Integer end:endIndexes){
            responseHypothesis = responseHypothesis || wordBreak(arr,end+1);
            if(responseHypothesis) break;
        }
        if(responseHypothesis){
            dp[start] = 1;
        }
        else{
            dp[start] = -1;
        }
        return responseHypothesis;
    }


}
