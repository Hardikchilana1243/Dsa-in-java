class Solution {
    class Node {
        Node children[] = new Node[26];
        List<String> suggestions = new ArrayList<>();
    }
    Node root = new Node();

    public void insert(String word) {
        Node curr = root;
        for (char ch : word.toCharArray()) {
        int index = ch - 'a';

        if (curr.children[index] == null) {
            curr.children[index] = new Node();
        }

        curr = curr.children[index];

        if (curr.suggestions.size() < 3) {
            curr.suggestions.add(word);
        }

        }
     
    }
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        Arrays.sort(products);
        Node curr = root;
        for (String product : products){
            insert(product);
        }
        List<List<String>> ans = new ArrayList<>();
        boolean found = true;
        for(char ch : searchWord.toCharArray()) {
            int index = ch - 'a';

            if( found && curr.children[index] != null ){
                curr = curr.children[index];
                ans.add(curr.suggestions);
            }
            else {
                found = false;
                ans.add(new ArrayList<>());
            }
        }
        return ans;
    }
}