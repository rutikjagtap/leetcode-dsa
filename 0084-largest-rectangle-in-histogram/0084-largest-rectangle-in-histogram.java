class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] arr1 = new int[n];
        int[] arr2 = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()]>= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                arr1[i] = -1;
            }
            else{
                arr1[i] = st.peek();
            }
            st.push(i);
        }
        
        st.clear();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                arr2[i] = n;
            }
            else{
                arr2[i] = st.peek();
            }
            st.push(i);
        }
        int maxval = 0;
        for(int i=0;i<n;i++){
            int width = arr2[i] - arr1[i] -1;
            int maxv = width * heights[i];
            maxval = Math.max(maxval,maxv);
        }
        return maxval;
    }
}