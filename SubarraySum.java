//lc 560
import java.util.*;

class SubarraySum{
    public int subarraysum(int[] nums,int k){
        HashMap<Integer,Integer> h=new HashMap<>();
        int pre=0;
        h.put(0,1);
        int count=0;
        for(int i=0;i<nums.length;i++){
            pre+=nums[i];
            if(h.containsKey(pre-k)){
                count+=h.get(pre-k);
            }
            h.put(pre,h.getOrDefault(pre,0)+1);
        }
        return count;
    }
    public static void main(String[] args){
        SubarraySum obj=new SubarraySum();

        int[] nums={1,1,1};
        int k=2;
        System.out.println(obj.subarraysum(nums,k));
    }
}