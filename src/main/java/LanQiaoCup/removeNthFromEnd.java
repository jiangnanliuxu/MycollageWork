package LanQiaoCup;

import java.util.List;

public class removeNthFromEnd {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dumpyHead=new ListNode(0);
        dumpyHead.next=head;
        ListNode cur=dumpyHead;
        ListNode fast=dumpyHead;
        for (int i=0;i<n;i++){
            fast=fast.next;
        }
        while(fast.next!=null){
            fast=fast.next;
            cur=cur.next;
        }
        cur.next=cur.next.next;
        return dumpyHead.next;
    }

}
