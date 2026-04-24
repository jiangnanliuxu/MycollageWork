package LanQiaoCup;

public class reverseList {
    public ListNode reverseList(ListNode head) {
      return   reverse(null,head);
    }
    public ListNode reverse(ListNode cur,ListNode prev){
        if (prev==null) return cur;
        ListNode temp=prev.next;
        prev.next=cur;
        return reverse(prev,temp);
    }
}
