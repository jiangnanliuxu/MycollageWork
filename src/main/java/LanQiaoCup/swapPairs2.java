package LanQiaoCup;

import java.util.List;

public class swapPairs2 {
    public ListNode swapPairs(ListNode head) {
        ListNode dumpyHead=new ListNode(0);
        dumpyHead.next=head;
        reverse(dumpyHead);
        return dumpyHead.next;
    }
    public void reverse(ListNode cur){
        if (cur.next==null || cur.next.next==null) return;
        ListNode first=cur.next;
        ListNode second=cur.next.next;
        ListNode third=cur.next.next.next;
        cur.next=second;
        second.next=first;
        first.next=third;
        reverse(first);
    }
}
