package com.rv.bytebytego.trie;

public class InsertAndSearchWordWildcard {

    private Trie head;

    public InsertAndSearchWordWildcard() {
        this.head = new Trie();
    }

    public void insert(String word) {
        Trie iterator = head;
        for (int index = 0; index < word.length(); index++) {
            if (!iterator.child.containsKey(word.charAt(index)))
                iterator.child.put(word.charAt(index), new Trie());
            iterator = iterator.child.get(word.charAt(index));
        }
        iterator.isEnd = true;
    }

    public boolean search(String str) {
        return searchHelper(str, head, 0);
    }

    private boolean searchHelper(String str, Trie head, int i) {
        boolean isFound = false;
        if (i == (str.length()-1) && str.charAt(i) == '.') {
            for (char c: head.child.keySet()) {
                isFound = isFound || head.child.get(c).isEnd;
                if (isFound) return true;
            }
            return isFound;
        } else if (str.charAt(i) == '.') {
            for(Character c: head.child.keySet()) {
                isFound = (isFound || searchHelper(str, head.child.get(c), i+1));
                if (isFound) return true;
            }
        } else if (i == (str.length()-1)){
            return head.child.get(str.charAt(i)).isEnd;
        } else {
            return searchHelper(str, head.child.get(str.charAt(i)), i+1);
        }
        return false;
    }
}
