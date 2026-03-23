import java.util.*;

class twosum {
    public int[] twosum(int[] n, int t){
        int l=0,r=n.length-1;
        while(l<r){
            int sum=n[l]+n[r];
            if(sum==t){
                return new int[]{l,r};
            }else if(sum<t){
                l++;
            }else{
                r--;
            }
        }
        return new int[]{};
    }
    public static void main(String[] args) {
        int[] n = {2, 7, 11, 15};
        int t = 10;
        twosum obj = new twosum();
        int[] result = obj.twosum(n, t);
        if (result.length == 2) {
        System.out.println("Indices: " + result[0] + ", " + result[1]); // Output: Indices: 0, 1
        } else {
            System.out.println("No two elements found that sum up to the target.");
        }
    }
}
