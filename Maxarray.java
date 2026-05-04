import java.util.*;
class Maxarray {
    public double findmax(int nums[],int k){
        double sum=0;
        for (int i=0;i<k;i++){
            sum+=nums[i];
        }

        double m=sum;
        for (int i=k;i<nums.length;i++){
            sum=sum-nums[i-k]+nums[i];
            m=Math.max(m,sum);
        }
        return m/k;

    }
    public static void main(String args[]){
        Maxarray n=new Maxarray();
        int c[]={1,12,-5,-6,50,3};
        System.out.println(n.findmax(c,4));
    }
    
}
