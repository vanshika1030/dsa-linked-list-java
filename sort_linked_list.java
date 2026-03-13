

public class sort_linked_list {
    public static void main(String[] args) {
        
        
    }

    //main calling recursive func here:

    public ListNode sort_ll(ListNode head){
        
        if(head==null || head.next==null){
            return head;
        }

       ListNode mid = middleNode(head);
        ListNode rightHead = mid.next;
        //vvimp mark mid.next as null.
        mid.next = null;

        ListNode left = sort_ll(head);
        ListNode right = sort_ll(rightHead);

        return merged(left, right);
    }

    // code to merge two sorted linked list:
    public static ListNode merged(ListNode left, ListNode right){
        ListNode dummyhead = new ListNode();
        ListNode tail = dummyhead;

        while(left.next!=null && right.next!=null){
            if(left.val<right.val){
                tail.next = left;
                left = left.next;

            }
            else{
                tail.next=right;
                right = right.next;

            }
            tail= tail.next;
        }

        if(left!=null){
            tail.next = left;

        }
        if(right!=null) tail.next = right;
        return dummyhead.next;
    }

    //code to get the middle node of a linkedlist
     public static ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }



}
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
    ListNode(){

    }
}




    
