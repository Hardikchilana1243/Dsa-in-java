class Solution {
    public String sortVowels(String s) {
        int n = s.length();
        char arr[] = s.toCharArray();
        int left = 0;
        int right = n - 1;
        char a[] = new char[n];
        int idx = 0;
        for(int i = 0; i < n; i++) {
            if(vowel(arr[i])){
                a[idx] = arr[i];
                idx++;
            }
        }
        Arrays.sort(a , 0 , idx);
        idx = 0;
        for(int i = 0; i < n; i++) {
            if(vowel(arr[i])) {
                arr[i] = a[idx];
                idx++;
            }
        }
        return new String(arr);
    }
    public boolean vowel(char c) {
        return c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U';
    }
}