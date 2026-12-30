package stack;


class Tile {
    int data;
    Tile below;

    public Tile(int data) {
        this.data = data;
        this.below = null;
    }
}

public class Stack {

   Tile top = null;

    public void push(int data) {
        Tile tile = new Tile(data);
        if (top == null) {
            top = tile;
        } else {
            tile.below = top;
            top = tile;
        }

    }

    public void printStack() {
        Tile current = top;
        while (current != null) {
            IO.print(current.data + " ");
            current = current.below;
        }
        IO.println();
    }

    private int pop() {
        Tile current = top;
        if (current.below != null) {
            top = current.below;
            return current.data;
        }
        return -1;
    }

    private int peek() {
        if (top.below != null) {
            return top.data;
        }
        return -1;
    }

    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.printStack();
        IO.println(stack.pop());
        stack.printStack();
        IO.println(stack.peek());
    }

}
