public class syntax{

    private  Node head;
    private Node tail;

    private int  size;
    public syntax(){
        this.size =0;
    }





    private class Node{
        int value;
        Node next;

        Node(int value){
            this.value= value;  
        }

        Node(int value,Node next){
            this.value= value;
            this.next= null;
        }

        public void insertLast(int val){
            Node node = new Node(val);
            tail.next= node;
            tail=node;
        }

        public void insertFirst(int val){
            Node node = new Node(val);
            node.next= head;
            head = node;
        }

        public void insert(int val, int idx){
            if(idx==0) {insertFirst(val);
                return;
            }
            if(idx==size) {
                insertLast(val);
                return;
            }

            Node temp = new Node(val)
            for(int i=1;i<=idx-1;i++){
                temp = temp.next;
            }
            Node node = new Node(val,temp.next);
            temp.next = node;
            size++;
        }


        public int deleteFirst(){
                // kuch nhi bss head hi delete krna hai
                int val = head.value;
                head = head.next;
                if(head==tail){
                    tail= null;
                } 
                size--;
                return val;
                
        }

        //singly ll mein tc n ja rhi coz no prev ka track
        public int deleteLast(){
            if(size<=1) return deleteFirst();

            Node secondLast = get (size-2);
            int val = tail.value;

            tail = secondLast;
            tail.next = null;

            return val;
            
        }

        public Node get(int index){
            Node node= head;
            for(int i=0;i<index;i++) {
                node = node.next;
            }
            return node;
        }

        public int delete (int idx){
            if(idx==0) {
                return deleteFirst();
                
            }
            if(idx== size-1) return deleteLast();

           
            

            Node prev_node = get(idx-1);
            Node curr = prev_node.next;
            int val = curr.value;

            prev_node.next = curr.next;

            size--;

            return val;

            
        }

        public Node find (int val){
            Node node = head;
            while(node!=null) {
                if(node.value == val) {
                    return node;
                }
                node = node.next;
            }

            return null;
        }
    }













    public static void main(String[] args) {
        syntax ll = new syntax();
    }
}