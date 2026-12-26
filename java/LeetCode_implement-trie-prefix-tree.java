class Trie {
    private static class Node {
        Node[] children = new Node[27]; // 알파뱃 숫자만큼 -> 있으면 다음 세팅으로 넘어감
        boolean isEnd; // 이게 마지막인지 판단
    }

    private final Node root;

    public Trie() {
        root = new Node();
    }
    
    public void insert(String word) {
        inserter(0, word, root);
    }

    private void inserter(int index, String word, Node node) {
        // 마지막 위치면 마지막 표시하고 나옴
        if(index == word.length()) {
            node.isEnd = true;
            return;
        }
        // 현 위치 알파뱃 확인
        int now = word.charAt(index) - 'a';

        // 현 위치에 값이 없다면 현 위치 문자에 대한 객체 생성
        if(node.children[now] == null) {
            Node next = new Node();
            node.children[now] = next;
        }

        // 있으면 그냥 글로 가면 됨. 다음 위치로 저장하러 이동
        inserter(index+1, word, node.children[now]);
    }
    
    public boolean search(String word) {
        return finder(0, word, root, false);
    }

    private boolean finder(int index, String word, Node node, boolean startsWith) {
        // 마지막 위치이면, 그냥 찾는거면 단어 끝이어야 하고 startsWith 면 있으면 됨
        if(index == word.length()) {
            return node.isEnd || startsWith;
        }
        // 해당 위치에 뭐 없으면 검색 실패
        if(node.children[word.charAt(index) - 'a'] == null) return false;

        // 다음 위치 검색
        return finder(index+1, word, node.children[word.charAt(index) - 'a'], startsWith);
    }
    
    public boolean startsWith(String prefix) {
        return finder(0, prefix, root, true);
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */
