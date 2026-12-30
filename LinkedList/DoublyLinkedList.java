package LinkedList;

class DoubleNode {
    DoubleNode prev;
    int data;
    DoubleNode next;

    public DoubleNode(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class DoublyLinkedList {

    DoubleNode head = null;

    public void add(int data) {
        DoubleNode newNode = new DoubleNode(data);
        if (head == null) {
            head = newNode;
        } else {
            DoubleNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
            newNode.prev = current;
        }
    }

    public void addFirst(int data) {
        DoubleNode newNode = new DoubleNode(data);
        newNode.next = head;
        head.prev = newNode;
        head = newNode;

    }

    public int delete(int data) {
        DoubleNode current = head;
        DoubleNode prev = null;
        while (current != null) {
            if (current.data == data) {
                if(prev==null){
                    head = current.next;
                    head.prev = null;
                    return current.data;
                }else{
                    prev.next = current.next;
                    current.next.prev = prev;
                    return current.data;
                }

            } else {
                prev = current;
                current = current.next;
            }

        }
        return -1;
    }

   

    public void print() {
        DoubleNode current = head;
        while (current != null) {
            IO.print(current.data + " ");
            current = current.next;
        }
        IO.println();
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.addFirst(0);
        // list.add(2,1);
        list.delete(10);
        list.print();
    }

}
