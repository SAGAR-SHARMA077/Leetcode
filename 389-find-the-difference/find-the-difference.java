class Solution {
    public char findTheDifference(String s, String t) {
        // int[] a = new int[26];
        // for(int i=0;i<s.length();i++){
        //     char c = s.charAt(i);
        //     char x = t.charAt(i);
        //     a[c-'a']++;
        //     a[x-'a']--;
        // }
        // a[t.charAt(t.length()-1)-'a']--;
        // int d=0;
        // for(int i=0;i<26;i++){
        //     if(a[i]!=0){
        //         d=i;
        //         break;
        //     }
        // }
        // return (char)(d+'a');

        int xor =0;
        for(int i=0;i<s.length();i++){
            xor ^= s.charAt(i);
        }
        for(int i=0;i<t.length();i++){
            xor ^= t.charAt(i);
        }

        return (char)xor;
            }
}