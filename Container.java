import java.util.*;
class Container {

    public int maxa(int[] height) {
        int l = 0, r = height.length -1;
        int max=Integer.MIN_VALUE;

    
        while(l<r){
            int h=Math.min(height[l],height[r]);
            int w=r-l;
            int area=h*w;
            max=Math.max(max,area);
            if(height[l]<height[r]){
                l++;
            } else {
                r--;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        Container obj = new Container();
        int result = obj.maxa(height);
        System.out.println(result); // Output: 49
    }
    
}
