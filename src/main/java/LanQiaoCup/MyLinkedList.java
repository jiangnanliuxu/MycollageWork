package LanQiaoCup;

public class MyLinkedList {
    int size;
    ListNode head;
    public MyLinkedList() {
        size = 0;
        head = new ListNode(0);
    }
    public int get(int index) {
        if (index>=size || index<0) return -1;
        ListNode transform=head;
        for (int i=0;i<=index;i++){
            transform=transform.next;
        }
        return transform.val;
    }

    public void addAtHead(int val) {
        addAtIndex(0, val);
    }

    public void addAtTail(int val) {
        addAtIndex(size, val);
    }

    public void addAtIndex(int index, int val) {
        if (index > size) {
            return;
        }
        if (index < 0) {
            index = 0;
        }
        ListNode transform=head;
        for (int i=0;i<index;i++){
            transform=transform.next;
        }
        ListNode Add=new ListNode(val);
        Add.next=transform.next;
        transform.next=Add;
        size++;
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index >= size) {
            return;
        }
        size--;
        ListNode transform=head;
        for (int i=0;i<index;i++){
            transform=transform.next;
        }
        transform.next=transform.next.next;
    }
}


