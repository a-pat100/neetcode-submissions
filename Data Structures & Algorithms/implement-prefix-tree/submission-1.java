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
        return search(root,word.toCharArray(),0);
    }

    public boolean search(TrieNode node, char[] arr, int index){

        if(index == arr.length){
            return node.isEndOfWord;
        }
        
        if(node.children[arr[index] - 'a']==null){
            return false;
        }
        else return search(node.children[arr[index] - 'a'],arr,++index);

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
