import java.util.Arrays;
class cr {
    public static int cr(String s,int k){
        int count[]=new int[26];
        int l=0,maxFreq=0,ml=0;
        for(int r=0;r<s.length();r++){
            count[s.charAt(r)-'A']++;
            maxFreq=Math.max(maxFreq,count[s.charAt(r)-'A']);
            if((r-l+1)-maxFreq>k){
                count[s.charAt(l)-'A']--;
                l++;
            }
            ml=Math.max(ml,(r-l+1));
        }
        return ml;
    }
    public static void main(String[] args){
        String s="AABABBA";
        int k=1;
        System.out.println(cr(s,1));
    }
}