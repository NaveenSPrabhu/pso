//lc 303

class NumArray{
    int pre[];

    public NumArray(int nums[]){
        pre=new int[nums.length+1];
        pre[0]=0;
        for(int i=0;i<nums.length;i++){
            pre[i+1]=pre[i]+nums[i];
        }
    }

    public int SumRange(int l,int r){
        return pre[r+1]-pre[l];
    }

    public static void main(String[] args){
        int nums[]={1,2,3,4,5};

        NumArray obj = new NumArray(nums);
        System.out.println(obj.SumRange(0,4));
    }
}