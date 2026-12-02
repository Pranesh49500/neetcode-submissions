class Solution {
    public boolean isValid(String s) {
        Stack<Character> st= new Stack<>();
        if(s.length()==1)
            return false;
        for(char c:s.toCharArray()){
            if(c=='(' || c=='[' || c=='{')
                st.push(c);
            else{
                if(!st.isEmpty()){
                    int top= st.pop();
                    if(!((c==']' && top=='[') || (c=='}' && top=='{') || (c==')' && top=='(')) )
                        return false;
                }
                else
                 return false;
            }
        }
        return st.isEmpty();
    }
}
