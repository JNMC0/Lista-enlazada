public class SinglyLinkedList {
    private Node head;

    public void add(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next!=null) {
            current = current.next;
        }
        current.next = new Node(data);
    }

    public boolean contains(int data){
        Node current = head;
        while (current.next!=null) {
            if (current.data == data) return true;
            current = current.next;
        }
        return false;
    }

    
    public void remove(int data){
        if(head == null) return;

      
        if(head.data == data){
            head = head.next;
        }

        Node current = head;
       
        while (current.next!=null && current.next.data!=data) {
            current = current.next;
        }
        
        current.next = current.next.next;
    }

  
    public void print(){
        Node current = head;
    
        while (current!=null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("null");
    }

    public Pair splitEvenOdd() {
        SinglyLinkedList evenList = new SinglyLinkedList();
        SinglyLinkedList oddList = new SinglyLinkedList();

        Node current = this.head;

        while (current != null) {
            if (current.data % 2 == 0) {
                evenList.add(current.data);
            } else {
                oddList.add(current.data);
            }
            current = current.next;
        }

        return new Pair(evenList, oddList);
    }
}