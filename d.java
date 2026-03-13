// inserting at position 1 in a doubly ll
public class doubly_LL{
     private  Node head;
    private Node tail;


    private int  size;
    public doubly_LL(){
        this.size =0;
    }





    private class Node{
        int value;
        Node next;
        Node prev;

        Node(int value){
            this.value= value;  
        }

        Node(int value,Node next){
            this.value= value;
            this.next= null;
        }

   
}


public  void insertFirst(int val){
    Node node = new Node(val);
    node.next = head;
    node.prev = null;
    if (head!=null){
        head.prev = node;
    }
    head = node;

}



     public static void main(String[] args) {
        doubly_LL ll = new doubly_LL();
    }


}