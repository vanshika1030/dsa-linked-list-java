public class reverse_ll_recursion {

    static ListNode head;
    static ListNode tail;

    public static void main(String[] args) {

    }

    public static void reverse(ListNode node){
        if(node == tail){
            head = tail;
            return;
        }
        //ghuste jaao akhir tk jbtk last node na ajaye, last mein phir tail ko head bnadenge
        reverse(node.next);

        tail.next = node;
        tail = node;
        tail.next = null;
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