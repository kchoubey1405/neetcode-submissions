class PrefixTree {
    Node root;
    public PrefixTree() {
        root = new Node(false);
    }

    public void insert(String word) {
        Node node=root;
        for(char c:word.toCharArray()){
            if(node.links[c-'a']==null){
                node.links[c-'a'] = new Node(false);
            }
            node = node.links[c-'a'];
        }
        node.flag=true;
    }

    public boolean search(String word) {
        Node node=root;
        for(char c:word.toCharArray()){
            if(node.links[c-'a']==null){
                return false;
            }
            node = node.links[c-'a'];
        }
        return node.flag;
    }

    public boolean startsWith(String prefix) {
        Node node=root;
        for(char c:prefix.toCharArray()){
            if(node.links[c-'a']==null){
                return false;
            }
            node = node.links[c-'a'];
        }
        return true;
    }
}

class Node{
    Node[] links;
    boolean flag=false;
    Node(boolean flag){
        this.links = new Node[26];
        this.flag=flag;
    }
}
