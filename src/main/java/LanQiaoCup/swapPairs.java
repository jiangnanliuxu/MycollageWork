package LanQiaoCup;

public class swapPairs {
    public ListNode swapPairs(ListNode head) {
        ListNode dumpyHead=new ListNode(0);
        dumpyHead.next=head;
        ListNode cur=dumpyHead;
        while(cur.next!=null && cur.next.next!=null){
            ListNode tempt=cur.next;
            ListNode second=tempt.next.next;
            cur.next=cur.next.next;
            cur.next.next=tempt;
            tempt.next=second;
            cur=tempt;
        }
        return dumpyHead.next;
    }
}
