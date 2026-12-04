class Solution {
    public String reverseVowels(String s) {
        int n = s.length();
        char arr[] = s.toCharArray();
        int left = 0;
        int right = n - 1;
        while(left < right) {
            while(left < right && !vowel(arr[left])) left++;
            while(left < right && !vowel(arr[right])) right--;
            if(left < right) {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
        return new String(arr);
    }
    public boolean vowel(char c) {
        return c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U';
    }
}