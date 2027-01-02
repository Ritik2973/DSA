class Solution {
    public int longestValidParentheses(String s) {
        Deque<Integer> st=new ArrayDeque<>();
        st.push(-1);
        int maxlen=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                st.push(i);
            }else{
                st.pop();
                if(st.isEmpty()){
                    st.push(i);
                }else{
                    int currlen=i-st.peek();
                    maxlen=Math.max(maxlen,currlen);

                }
            }
        }return maxlen;
        
        
    }
}