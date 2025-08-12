public class TrieNode {
    
    TrieNode[] children;
    
    boolean isEndOfWord;

    public TrieNode() {
      
        isEndOfWord = false;

        children = new TrieNode[26];
    }

    static void insert(TrieNode root, String key) {
    TrieNode curr = root;
    for (char c : key.toCharArray()) {
        if (curr.children[c - 'a'] == null) {
            TrieNode newNode = new TrieNode();
            curr.children[c - 'a'] = newNode;
        }
        curr = curr.children[c - 'a'];
    }
    curr.isEndOfWord = true;
    }

    static boolean search(TrieNode root, String key){

    TrieNode curr = root;

    for (char c : key.toCharArray()) {

        if (curr.children[c - 'a'] == null)
            return false;

        curr = curr.children[c - 'a'];
    }

    return curr.isEndOfWord;
    }

    boolean isPrefix(TrieNode root, String key){
    TrieNode current = root;
    for (char c : key.toCharArray()) {
        int index = c - 'a';
        if (current.children[index] == null) {
            return false;
        }
        current = current.children[index];
    }
    return true;
    }
    public static void main(String[] args) {
        Trie trie = new Trie();
        String[] arr
            = {"and", "ant", "do", "dad"};
        for (String s : arr) {
            trie.insert(s);
        }
        String[] searchKeys = { "do", "gee", "bat" };
        for (String s : searchKeys) {
            if (trie.search(s))
                System.out.print("true ");
            else
                System.out.print("false ");
        }
        System.out.println();
        String[] prefixKeys = { "ge", "ba", "do", "de" };
        for (String s : prefixKeys) {
            if (trie.isPrefix(s))
                System.out.print("true ");
            else
                System.out.print("false ");
        }
    }
}

class Trie {
    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String key) {
        TrieNode.insert(root, key);
    }

    public boolean search(String key) {
        return TrieNode.search(root, key);
    }

    public boolean isPrefix(String key) {
        return root.isPrefix(root, key);
    }
}
