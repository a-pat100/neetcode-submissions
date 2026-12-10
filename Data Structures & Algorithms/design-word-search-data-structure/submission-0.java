class WordDictionary {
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

    public boolean searchWithDot(String word){
        return searchWithDot(this.root,word.toCharArray(),0);
    }

    //making search recursive
    public boolean searchWithDot(TrieNode node,char[] arr, int index) {
        if(node == null) return false;
        if(index == arr.length){
            return node.isEndOfWord;
        }
        if(arr[index] == '.'){
            boolean response = false;
            for(TrieNode childNode:node.children){
                response = response || searchWithDot(childNode,arr,index+1);
            }
            return response;
        }
        else return searchWithDot(node.children[arr[index] - 'a'],arr,++index);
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

    public WordDictionary() {
        trie = new PrefixTree();
    }

    public void addWord(String word) {
        trie.insert(word);
    }

    public boolean search(String word) {
        return trie.searchWithDot(word);

    }
}
