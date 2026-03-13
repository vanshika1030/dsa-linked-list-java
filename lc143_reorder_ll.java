public class lc143_reorder_ll {
     public void reorderList(ListNode head) {
        ListNode mid = middleNode(head);
        ListNode s = reverse_iter(mid);
        ListNode f=head;

        while(f!=null && s!=null){
            ListNode temp = f.next;
            f.next = s;
            f=temp;

            ListNode temp2= s.next;
            s.next = f;
            s= temp2;
        }

        
    }

    public static ListNode middleNode(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

 public static ListNode reverse_iter(ListNode head){
        if(head==null) return head;
        ListNode prev = null;
        ListNode curr = head;
        ListNode next = head.next;

        while(curr != null){
            curr.next = prev;
            prev =curr;
            curr= next;
            if(next!=null){
                next = next.next;
            }

        
        }
        
        return prev;
    }
}
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}