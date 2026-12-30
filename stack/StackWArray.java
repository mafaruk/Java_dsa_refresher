package stack;



public class StackWArray {

    int[] arr = null;
    int top;
    int size;

    public StackWArray(int size) {
        this.arr = new int[size];
        this.top = -1;
        this.size = size;
    }

    private int pop() {
        if (top > -1) {
            int value = arr[top];
            arr[top] = 0;
            top--;
            return value;

        }else{
            IO.println("Underflow");
        }
        return -1;
    }

    private int peek(int index) {
        if (index < top) {
            return arr[index];
        }
        return -1;
    }

    private int peek() {
        if (top > -1) {
            return arr[top];
        }
        return -1;
    }

    private void push(int i) {
        if (top < size) {
            arr[++top] = i;
        }else{
            IO.println("Overflow");
        }
    }

    public void printStack() {
        for (int i : arr) {
            IO.print(i + " ");
        }
    }

    public static void main(String args[]) {

        StackWArray stack = new StackWArray(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.printStack();
        IO.println();
        IO.println(stack.pop());
        stack.printStack();
        IO.println();
        IO.println(stack.peek());
        IO.println(stack.peek(0));

    }

}
