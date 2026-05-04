public class reverse {
 static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val=val;
            this.next=null;
        }
    }
   
    public ListNode reverseL(ListNode head){
        ListNode prev=null,cur=head;
        while(cur!=null){
            ListNode temp=cur.next;
            cur.next=prev;
            prev=cur;
            cur=temp;
        }
        return prev;
    }
    public static void main(String args[]){
        reverse c=new reverse();
        
        ListNode head=new ListNode(1);
        head.next=new ListNode(2);
        head.next.next=new ListNode(3);
        ListNode x=c.reverseL(head);
        while(x!=null){
            System.out.println(x.val);
            x=x.next;
        }
        
    }   
}
