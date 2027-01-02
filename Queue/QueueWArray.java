package queue;

public class QueueWArray {

    int front = 0;
    int rear = -1;
    int size = 0;
    int currentSize = 0;
    int[] arr;

    public QueueWArray(int size) {
        this.size = size;
        this.arr = new int[size];
    }

    private void enqueue(int data) {

        if (currentSize < size) {
            rear = (rear+1)%size;
            currentSize++;
            arr[rear] = data;
        } else {
            IO.println("Queue is full");
        }

    }

    private int dequeue() {
        if (currentSize > 0) {
            int data = arr[front];
            front = (front+1)%size;
            currentSize--;
            return data;
        } else {
            IO.println("Queue is empty");
        }
        return -1;

    }

    private int peek() {
        return arr[front];

    }

    private void show() {
       int tFront = front;
       while(tFront!=rear){
        IO.print(arr[tFront]+" ");
        tFront = (tFront+1)%size;
       }
        IO.println();
    }

    public static void main(String[] args) {
        QueueWArray queue = new QueueWArray(5);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(30);
        queue.enqueue(30);
        queue.enqueue(30);
        queue.show();
        IO.println(queue.dequeue());
        queue.enqueue(30);
        IO.println(queue.peek());
        queue.show();
        IO.println(queue.dequeue());
        queue.show();
    }

}
