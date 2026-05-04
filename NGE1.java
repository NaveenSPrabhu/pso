import java.util.*;
class NGE1 {
    public int[] NGE1(int[] num1,int[] num2){
        HashMap<Integer,Integer> map=new HashMap<>();
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<num2.length;i++){
            while(!s.isEmpty()&&num2[i]>s.peek()){
                map.put(s.pop(),num2[i]);
            }
            s.push(num2[i]);

        }
        while(!s.isEmpty()){
            map.put(s.pop(),-1);
        }
        int ans[]=new int[num1.length];
        for(int i=0;i<num1.length;i++){
            ans[i]=map.get(num1[i]);
        }
        return ans;
    }
    public static void main(String[] args){
        NGE1 n=new NGE1();
        int num1[]={4,1,2};
        int num2[]={1,3,4,2};
        System.out.println(Arrays.toString(n.NGE1(num1,num2)));
    }
        
    
}
