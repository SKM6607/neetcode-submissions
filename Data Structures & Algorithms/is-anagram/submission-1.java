class Solution {
    public boolean isAnagram(String s, String t) {
        int[] ch=new int[26];
        int sub=97,slen=s.length(),tlen=t.length();
        if(slen!=tlen) return false;
        for(int i=0;i<slen;i++) ch[s.charAt(i)-sub]++;
        for(int j=0;j<tlen;j++) ch[t.charAt(j)-sub]--;
        for(int i=0;i<ch.length;i++) {
            if(ch[i]!=0) return false;
        }
        return true;
    }
}
