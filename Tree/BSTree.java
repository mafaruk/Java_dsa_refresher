package Tree;

class Node {
    Node left;
    int data;
    Node right;

    public Node(int data) {
        this.data = data;
    }

}

public class BSTree {

    Node root = null;

    private void insert(int data) {

        root = insertRec(root, data);
    }

    private Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
        } else {
            if (root.data > data) {
               root.left =  insertRec(root.left, data);
            } else if (root.data < data) {
                root.right = insertRec(root.right, data);
            }
        }
        return root;
    }

    private void InOrderShow() {
        inOrderRec(root);
    }

    private void inOrderRec(Node root) {
        if (root != null) {
            inOrderRec(root.left);
            IO.print(root.data + " ");
            inOrderRec(root.right);
        }

    }

    private void preOrderShow() {
        preOrderRec(root);
    }

    private void preOrderRec(Node root) {
        if (root != null) {
            IO.print(root.data + " ");
            preOrderRec(root.left);
            preOrderRec(root.right);
        }

    }

    private void postOrderShow() {
        postOrderRec(root);
    }

    private void postOrderRec(Node root) {
        if (root != null) {
            postOrderRec(root.left);
            postOrderRec(root.right);
            IO.print(root.data + " ");
        }

    }

    public static void main(String[] args) {
        BSTree tree = new BSTree();
        tree.insert(121);
        tree.insert(12);
        tree.insert(13456);
        tree.insert(14);
        tree.insert(156);
        tree.insert(16);
        tree.InOrderShow();
        IO.println();
        tree.postOrderShow();
        IO.println();
        tree.preOrderShow();
       

    }

}
