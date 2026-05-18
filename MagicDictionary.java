class MagicDictionary {
    private final TrieNode dict = new TrieNode();

    public MagicDictionary() {}

    public void buildDict(String[] dictionary) {
        for (String word : dictionary) {
            addWord(word);
        }
    }

    public boolean search(String searchWord) {
        return searchByReplaceOneChar(dict, searchWord, 0, false);
    }

    private void addWord(String word) {
        TrieNode current = dict;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            current.createIfNeeded(c);
            current = current.getChild(c);
        }
        current.isWord = true;
    }

    private boolean searchByReplaceOneChar(TrieNode current, String searchWord, int searchIndex, boolean replaced) {
        if (current == null) {
            return false;
        }
        if (searchIndex == searchWord.length()) {
            return replaced && current.isWord;
        }
        char ch = searchWord.charAt(searchIndex);
        for (char childChar = 'a'; childChar <= 'z'; childChar++) {
            if (current.getChild(childChar) == null) {
                continue;
            }
            if (childChar == ch
                    && searchByReplaceOneChar(current.getChild(childChar), searchWord, searchIndex + 1, replaced)) {
                return true;
            }
            if (childChar != ch
                    && !replaced
                    && searchByReplaceOneChar(current.getChild(childChar), searchWord, searchIndex + 1, true)) {
                return true;
            }
        }
        return false;
    }

    private static class TrieNode {
        private final TrieNode[] children = new TrieNode[26];
        private boolean isWord = false;

        public TrieNode() {}

        private void createIfNeeded(char c) {
            if (getChild(c) != null) {
                return;
            }
            children[c - 'a'] = new TrieNode();
        }

        private TrieNode getChild(char c) {
            return children[c - 'a'];
        }
    }
}

/*
 * Your MagicDictionary object will be instantiated and called as such:
 * MagicDictionary obj = new MagicDictionary();
 * obj.buildDict(dictionary);
 * boolean param_2 = obj.search(searchWord);
 */