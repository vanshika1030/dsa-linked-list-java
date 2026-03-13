public class palindrome_check_ll {

     public boolean isPalindrome(ListNode head) {
        ListNode first = head;
        ListNode mid = middleNode(head);
        ListNode second =reverse_iter(mid);     //reversing from mid till end
        int f=1;
        while(first!=null && second!=null){
            if(first.val!=second.val){
                f=0;
                break;  //yaha pe return nhi krya cozz abhi ll ko shi krna pdega jo rev krdiya hai humne, usko original bnana hoga phirse
            }
            first=first.next;
            second=second.next;
        }

        //jo modify kri hai list usko shi toh krdo
        reverse_iter(second);
        if (f==1) return true;
        return false;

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