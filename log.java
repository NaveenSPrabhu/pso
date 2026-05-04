import java.util.*;
class log {

    public int LongSubstring(String s){
        Set<Character> x=new HashSet<>();
        int l=0;
        int ml=0;
        for(int r=0;r<s.length();r++){
            if(!x.contains(s.charAt(r))){
             x.add(s.charAt(r));
             ml=Math.max(ml,r-l+1);
            }else{
                while(s.charAt(l)!=s.charAt(r)){
                    x.remove(s.charAt(l));
                    l++;
                }
                x.remove(s.charAt(l));
                l++;
                x.add(s.charAt(r));
            }
        }
        return ml;
    }
    public static void main(String args[]){
        log n=new log();
        String s="bbbbb";
        System.out.println(n.LongSubstring(s));
    }
    
}
