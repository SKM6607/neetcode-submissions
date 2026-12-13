class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(st.isEmpty()) {
                st.push(ch);
                continue;
            }
            char top=Character.valueOf(st.peek());
            if((top=='{' && ch=='}') || (top=='[' && ch==']' ) || (top=='(' && ch==')'))
                st.pop();
            else st.push(ch);
        }
        return st.isEmpty();
    }
}
