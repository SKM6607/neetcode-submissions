class Solution {
    int min(int a, int b) {
        return (a <= b) ? a : b;
    }
    int computeArea(int[] height, int m, int n) {
        return (n - m) * min(height[m], height[n]);
    }
    public int maxArea(int[] heights) {
        int area = 0;
        int m = 0, n = heights.length - 1;
        while (m < n) {
            int h1 = heights[m];
            int h2 = heights[n];
            int newArea = computeArea(heights, m, n);
            if (newArea > area)
                area=newArea;
            if(h1 < h2) m++;
            else n--;
        }
        return area;
    }
}
