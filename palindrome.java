//lc 125

class ValidPalindrome{
    public boolean isPalindrome(String s){
        int l=0,r=s.length()-1;
        while(l<r){
            char lc=s.charAt(l),rc=s.charAt(r);
            if(!Character.isLetterOrDigit(lc)){
                l++;
            }
            else if(!Character.isLetterOrDigit(rc)){
                r--;
            }else{
                if(Character.toLowerCase(lc)!= Character.toLowerCase(rc)){
                    return false;
                }
                l++;
                r--;
            }
        }
        return true;
    }
    public static void main(String args[]){
        ValidPalindrome obj=new ValidPalindrome();
        String s1="Heloo";
        System.out.println("Input"+s1+"->"+obj.isPalindrome(s1));
        String s2="madam";
        System.out.println("Input"+s2+"->"+obj.isPalindrome(s2));
    }
}