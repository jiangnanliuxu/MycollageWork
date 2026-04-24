package LanQiaoCup;

public class removeElements {
    public ListNode removeElements(ListNode head, int val) {
        ListNode newHead=new ListNode(-1);
        newHead.next=head;
        ListNode cur=newHead;
        while(cur.next!=null){
            if (cur.next.val==val){
                cur.next=cur.next.next;
            }else {
                cur=cur.next;
            }
        }
       return newHead.next;
    }
}
