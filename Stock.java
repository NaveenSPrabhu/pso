import java.util.*;
class Stock {
    Stack<int []> stack;
    public Stock(){
        stack=new Stack<>();
    } 
    public int next(int price){
    int span=1;
    while(!stack.isEmpty()&&stack.peek()[0]<=price){
        span+=stack.pop()[1];
    }
    stack.push(new int[]{price,span});
    return span;
}
public static void main(String[] args){
    Stock s=new Stock();
    int prices[]={100,80,60,70,60,75,85};
    for(int i:prices){
        System.out.println("Price: "+i+" Span: "+s.next(i));
    }
}
}