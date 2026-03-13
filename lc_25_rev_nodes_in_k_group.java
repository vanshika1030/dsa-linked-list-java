public class lc_25_rev_nodes_in_k_group {
   public ListNode reverseKGroup(ListNode head, int k) {

    int length = 0;
    ListNode temp = head;

    // find length
    while(temp != null){
        length++;
        temp = temp.next;
    }

    int left = 1;
    int right = k;

    while(right <= length){
        head = reverseBetween(head, left, right);

        left += k;
        right += k;
    }

    return head;
}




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