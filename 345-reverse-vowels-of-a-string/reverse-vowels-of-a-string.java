class Solution {
    public String reverseVowels(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++) { 
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                sb.append(ch);
            }
        }
        sb = sb.reverse();
        String str = "";
        int idx = 0;
        for(int i = 0; i < n; i++) { 
            char ch = s.charAt(i);
            if( ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                str += sb.charAt(idx);
                idx++;
            }
            else if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                str += sb.charAt(idx);
                idx++;
            }
            else {
                str += ch;
            }
        }
        return str;
    }
}