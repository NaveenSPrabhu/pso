class middle{
    static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val=val;
            this.next=null;
        }
    }
   
    public ListNode middle(ListNode head){
        ListNode slow=head,fast=head;
        if(head==null||head.next==null) return head;
         while(fast!=null&& fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public static void main(String args[]){
        middle c=new middle();
        
        ListNode head=new ListNode(1);
        head.next=new ListNode(2);
        head.next.next=new ListNode(3);
        System.out.println(c.middle(head).val);
    }
    
}
