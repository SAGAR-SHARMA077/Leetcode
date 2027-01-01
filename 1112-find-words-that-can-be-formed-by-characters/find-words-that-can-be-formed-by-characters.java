class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] a = new int[26];
        for(int i=0;i<chars.length();i++){
            a[chars.charAt(i)-'a']++;
        }

        int res =0;
        for(String w : words){
            boolean ok = true;
            int[] b = new int[26];
            for(int i=0;i< w.length();i++){
                
                b[w.charAt(i)-'a']++;
            }
            for(int i=0;i<26;i++){
                if(b[i]>a[i]){
                    ok = false;
                    break;
                }
            }
            if(ok){
                res += w.length();
            }
        }
        return res;
    }
}