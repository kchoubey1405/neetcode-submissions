class WordDictionary {
    Node root;
    public WordDictionary() {
        root = new Node(false);
    }

    public void addWord(String word) {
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
        Node node = root;
        return dfs(word,node,0);   
    }
    public boolean dfs(String word, Node node , int ind){
        if(ind==word.length()){
            return node.flag;
        }
        char c = word.charAt(ind);
        if(c=='.'){
            for(int i=0;i<26;i++){
                if(node.links[i]!=null){
                    if(dfs(word,node.links[i],ind+1)) return true;
                }	
            }
        }else{
            if(node.links[c-'a']==null){
                return false;
            }
            return dfs(word,node.links[c-'a'],ind+1);
        }
        return false;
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
