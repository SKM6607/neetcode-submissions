class Solution {
    public boolean isPalindrome(String s) {
        char p,q;
        int i=0,j=s.length()-1;
        while(i<j)
        {
            p=Character.valueOf(s.charAt(i));
            q=Character.valueOf(s.charAt(j));
            if(!Character.isLetterOrDigit(p)) {
                i++;
                continue;
            }
            if(!Character.isLetterOrDigit(q)) {
                j--;
                continue;
            }
            if(Character.toLowerCase(p)!=Character.toLowerCase(q)) return false;
            i++;
            j--;
        }
        return true;
    }
}
