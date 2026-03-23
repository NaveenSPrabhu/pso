import java.util.*;
class ThreeSum {

  
     public List<List<Integer>> threeSum(int[] nums){
        int n=nums.length;
        Arrays.sort(nums);
        List<List<Integer>> al=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(i>0 && nums[i]==nums[i-1])continue;
            int j=i+1;
            int k=n-1;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                if(sum==0){
                    al.add(Arrays.asList(nums[i],nums[j],nums[k]));
                    j++;
                    k--;
                    while(j<k && nums[j]==nums[j-1])j++;
                    while(j<k && nums[k]==nums[k+1])k--;

                }else if(sum<0){
                    j++;
                }else{
                    k--;
                }

            }
        }
        return al;
    }
    
    public static void main(String[] args) {
        int[] nums = {4, -2, -2, -2, 0, 1, 2, 2, 2};
        ThreeSum obj = new ThreeSum();
        List<List<Integer>> result = obj.threeSum(nums);
        System.out.println(result); // Output: [[-1, -1, 2], [-1, 0, 1]]
    }
}
