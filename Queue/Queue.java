package queue;

class Node {
    int data;
    Node behind;

    public Node(int data) {
        this.data = data;
        this.behind = null;

    }
}

public class Queue {

    Node front = null;
    Node rear = null;

    private void enqueue(int data) {
        Node newNode = new Node(data);
        if (front == null) {
            front = newNode;
            rear = front;
        } else {
            rear.behind = newNode;
            rear = newNode;
        }

    }

    private int dequeue() {
        int data = front.data;
        front = front.behind;
        return data;
    }
    
    private int peek() {
        return front.data;
    }

    private void show() {
        Node current = front;
        while (current != null) {
            IO.print(current.data + " ");
            current = current.behind;
        }
        IO.println();
    }

    public static void main(String[] args) {
        Queue queue = new Queue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60);
        queue.show();
        IO.println(queue.dequeue());
        queue.enqueue(70);
        IO.println(queue.peek());
        queue.show();
        IO.println(queue.dequeue());
        queue.show();
    }

}
