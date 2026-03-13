public class rotate_list {
      public ListNode rotateRight(ListNode head, int k) {


        if(head == null || head.next == null) return head;
        
        //len calculate bcz doing k%len is crucial.

        int len = 0;
        ListNode temp = head;
        while(temp!=null){
            len++;
            temp = temp.next;
        }

        ListNode node =head;

         k= k%len;


        if(k == 0) return head;

        //start se kitno ko bachana hai aur touch bhi nhi krna?
        int save_starts = len-k;
        
      
        for(int i=1;i<save_starts;i++){
            node = node.next;
        }


        //start mein se jo last mein aya hai, uska next element becomes new head (rotate krne k baad) and vo khud tail bnado ab final ll ki.
        ListNode headnew = node.next;
        node.next=null;

        
        //purani wli ie given ll ki tail nikalenge coz usko original se connect krna h na.

        ListNode tailold = headnew;

        while(tailold.next!=null){
            tailold= tailold.next;
        }

        tailold.next = head;

        return headnew;
        
    }
}
