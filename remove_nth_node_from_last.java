public class remove_nth_node_from_last {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode newhead= reverse_iter(head);
        ListNode newheadDummy = newhead;
        int i =1;
        while(newhead!=null ){
            i++;
            if(i==n) {

                newhead=newhead.next.next;
            }
            else{
                newhead = newhead.next;
            }
        }

        reverse_iter(newheadDummy);
        return newhead;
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