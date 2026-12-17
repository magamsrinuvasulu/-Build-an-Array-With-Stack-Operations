class LargestRectangleArea{
    public int largestRectangleArea(int[] heights) {
        int max=0;
        int n=heights.length;
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<=n;i++){
            int cur=(i==n)?0:heights[i];
            while(!st.isEmpty()&&cur<heights[st.peek()]){
                int h=heights[st.pop()];
                int width=st.isEmpty()?i:i-st.peek()-1;
                max=Math.max(max,h*width);
            }
            st.push(i);
        }
        return max;
    }
}