public class reverse_ll_2 {

    //leetcode 92
public ListNode reverseBetween(ListNode head, int left, int right) {
      if(head == null || left == right) return head;

    ListNode node = head;

   // 1 less than left tk move krrhe bcz we have to mark it as last_out
    for(int i = 1; i < left-1; i++){
        node = node.next;
    }


    ListNode last_out = node;          
    ListNode prev = node.next;

    //edge cases
    if(left == 1){
            last_out = null;
            prev = head;
    }
     else {
            last_out = node;
            prev = node.next;
    }     

    ListNode curr = prev.next;
    ListNode upcoming = curr.next;

    int diff = right - left;

    for(int i = 0; i < diff; i++){
        curr.next = prev;
        prev = curr;
        curr = upcoming;
        if(upcoming!=null) upcoming = upcoming.next;
    }


    
    if(last_out != null){
        last_out.next.next = curr;
        last_out.next = prev;
    } 
    //edge cases
    else {
        head.next = curr;
        head = prev;
    }     

    return head;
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