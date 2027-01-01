package Tree;

class QueueNode {
    Node data;
    QueueNode behind;

    public QueueNode(Node data) {
        this.data = data;
        this.behind = null;

    }
}

class Queue {
    QueueNode front = null;
    QueueNode rear = null;

    public void enqueue(Node data) {
        QueueNode newNode = new QueueNode(data);
        if (front == null) {
            front = newNode;
            rear = front;
        } else {
            rear.behind = newNode;
            rear = newNode;
        }

    }

    public Node dequeue() {
        Node data = front.data;
        front = front.behind;
        return data;
    }

    // private Node peek() {
    //     return front.data;
    // }

    // private void show() {
    //     QueueNode current = front;
    //     while (current != null) {
    //         IO.print(current.data + " ");
    //         current = current.behind;
    //     }
    //     IO.println();
    // }
}

class TreeInfo {
    int diam;
    int ht;

    public TreeInfo(int diam, int ht) {
        this.diam = diam;
        this.ht = ht;
    }
}

public class BinaryTreeBuildPreOrder {

    int index = -1;

    private Node insert(int[] arr) {
        index++;
        if (arr[index] == -1) {
            return null;
        }
        Node node = new Node(arr[index]);
        node.left = insert(arr);
        node.right = insert(arr);
        return node;
    }

    private void inOrder(Node root) {
        if (root != null) {
            inOrder(root.left);
            IO.print(root.data + " ");
            inOrder(root.right);
        }

    }

    private void postOrder(Node root) {
        if (root != null) {
            postOrder(root.left);
            postOrder(root.right);
            IO.print(root.data + " ");
        }

    }

    private void preOrder(Node root) {
        if (root != null) {
            IO.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);

        }

    }

    private void levelOrder(Node root) {
        Queue que = new Queue();
        que.enqueue(root);
        que.enqueue(null);
        while (que.front != null) {

            root = que.dequeue();
            if (root == null) {
                IO.println();
                if (que.front == null) {
                    break;
                } else {
                    que.enqueue(null);
                }
            } else {

                IO.print(root.data + " ");
                if (root.left != null) {
                    que.enqueue(root.left);
                }
                if (root.right != null) {
                    que.enqueue(root.right);
                }
            }

        }

    }

    private int countOfNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftNode = countOfNodes(root.left);
        int rightNode = countOfNodes(root.right);
        return leftNode+rightNode+1;
    }

    private int sumOfNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftNode = sumOfNodes(root.left);
        int rightNode = sumOfNodes(root.right);
        return leftNode+rightNode+root.data;
    }

    private int height(Node root){
        if(root==null){
            return 0;
        }
        int leftNode = height(root.left);
        int rightNode = height(root.right);
        return Math.max(leftNode, rightNode)+1;
    }

    private int diameter(Node root){
        if(root==null){
            return 0;
        }
        int diamL = diameter(root.left);
        int diamR = diameter(root.right);
        int diamH = height(root.left) + height(root.right)+1; 

        return Math.max(diamH, Math.max(diamL,diamR));
    }

     private TreeInfo diameter2(Node root){
        if(root==null){
            return new TreeInfo(0, 0);
        }
        TreeInfo lTree = diameter2(root.left);
        TreeInfo rTree = diameter2(root.right);
        int height = Math.max(lTree.ht, rTree.ht)+1; 
        int diam = Math.max(lTree.ht+rTree.ht+1, Math.max(lTree.diam,rTree.diam));
        return new TreeInfo(diam, height);
    }

    private static boolean isSubtree(Node tree, Node subtree){
        if(subtree==null){
            return true;
        }
        if(tree==null){
            return false;
        }

        if(tree.data==subtree.data){
            return isIdentical(tree, subtree);
            //return isIdentical(tree.left, subtree.left) && isIdentical(tree.right, subtree.right);
        }else{
            return isSubtree(tree.left, subtree) || isSubtree(tree.right,subtree);
        }
        
    }

    private static boolean isIdentical(Node treeLeft, Node subtreeLeft) {
        if(treeLeft==null && subtreeLeft==null){
            return true;
        }

        if(treeLeft==null || subtreeLeft==null){
            return false;
        }
        if(treeLeft.data==subtreeLeft.data){
            return isIdentical(treeLeft.left, subtreeLeft.left) && isIdentical(treeLeft.right, subtreeLeft.right);
        }
        return false;

    }

    public static void main(String[] args) {
        BinaryTreeBuildPreOrder tree = new BinaryTreeBuildPreOrder();
        int arr[] = new int[] { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, 9, -1, -1 };
        Node root = tree.insert(arr);
        tree.inOrder(root);
        IO.println();
        tree.postOrder(root);
        IO.println();
         tree.preOrder(root);
        IO.println();
        tree.levelOrder(root);
        IO.println("Total no of nodes "+tree.countOfNodes(root));
        IO.println("Sum of nodes "+tree.sumOfNodes(root));
        IO.println("Height of tree "+tree.height(root));
        IO.println("Diameter of tree "+tree.diameter(root));
        IO.println("Diameter of tree "+tree.diameter2(root).diam);
        int arr1[] = new int[] {3, -1, 6, -1, 9, -1, -1 };
        BinaryTreeBuildPreOrder tree2 = new BinaryTreeBuildPreOrder();
        Node root2 = tree2.insert(arr1);
        tree2.inOrder(root2);
        IO.println();
        tree2.levelOrder(root2);
        IO.println();
        IO.println("Is root2 subtree of root "+isSubtree(root, root2));

    }

}
