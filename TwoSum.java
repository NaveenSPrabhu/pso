//lc 167

class TwoSum{
 public int[] twosum(int nums[],int t){
    int l=0,r=nums.length-1;
    while(nums[l]+nums[r]!=t){
        if(nums[l]+nums[r]<t){
            l++;
        }else{
            r--;
        }
    }
    return new int[]{l+1,r+1};
 }
 public static void main(String args[]){
    TwoSum obj = new TwoSum();

    int n[]={1,2,6,9,10};
    int r[]=obj.twosum(n,8);
    System.out.println(r[0]+","+r[1]);
 }

}