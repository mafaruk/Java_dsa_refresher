package LinkedList;

class Node{

    int data;
    Node next;

    public Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class LinkedList {

    Node head = null;


    public void add(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = newNode;
        } else {
            Node current = head;
            while(current.next !=null){
                current = current.next;
            }
            current.next = newNode;
        }

    }

    public void  addFirst(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public int delete(int data){
        Node current = head;
        Node prev = null;
        while(current !=null){
            if(current.data==data){
                prev.next = current.next;
                return current.data;
            }else{
                prev = current;
                current = current.next;
            }
            
        }
        IO.println("element not found");
        return -1;
    }

    public void add(int index, int data){
        int tempndex = 0;
        Node newNode = new Node(data);
        Node current = head;
        Node prev = null;
        while(current.next!=null && tempndex !=index){
            prev = current;
            current = current.next;
            tempndex++;
        }
        prev.next = newNode;
        newNode.next = current;
    }

    public void print(){
        Node current = head;
        while(current !=null){
            IO.print(current.data + " ");
                current = current.next;
        }
        IO.println();
    }

    public void reverse(){
        
        Node prevNode = null;
        Node current  = head;
        Node nextNode = null;
        while(current!=null){
            nextNode = current.next;
            current.next = prevNode;

            prevNode = current;
            current = nextNode; 
        }
        head =  prevNode;
    }


    public static void main(String[] args){
        LinkedList list = new LinkedList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.addFirst(0);
        list.add(2,1);
        list.reverse();
        list.print();
    }



}
