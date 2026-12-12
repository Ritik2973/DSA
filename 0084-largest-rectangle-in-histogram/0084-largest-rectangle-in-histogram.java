class Solution {
    void nse(int arr[],int ans[]){
        Stack<Integer> st=new Stack<>();
        int n=arr.length;

        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[i]<=arr[st.peek()]){
                st.pop();
            }

            if(st.isEmpty())
                ans[i]=n;
            else
                ans[i]=st.peek();

            st.push(i);
        }
    }void pse(int arr[],int ans[]){
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[i]<=arr[st.peek()]){
                st.pop();
            }

            if(st.isEmpty())
                ans[i]=-1;
            else
                ans[i]=st.peek();

            st.push(i);
        }
    }public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int nse[]=new int[n];
        int pse[]=new int[n];

        nse(heights,nse);
        pse(heights,pse);

        int max=0;

        for(int i=0;i<n;i++){
            int width=nse[i]-pse[i]-1;
            int area=heights[i]*width;
            max=Math.max(max,area);
        }

        return max;
    }
}
