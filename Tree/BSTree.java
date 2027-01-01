package Tree;

import java.util.ArrayList;

class Node {
    Node left;
    int data;
    Node right;

    public Node(int data) {
        this.data = data;
    }

}

public class BSTree {

   


    private Node insert(Node root, int data) {
        if (root == null) {
            root = new Node(data);
        } else {
            if (root.data > data) {
                root.left = insert(root.left, data);
            } else if (root.data < data) {
                root.right = insert(root.right, data);
            }
        }
        return root;
    }

    

    private void inOrder(Node root) {
        if (root != null) {
            inOrder(root.left);
            IO.print(root.data + " ");
            inOrder(root.right);
        }

    }

  

    private void preOrder(Node root) {
        if (root != null) {
            IO.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
        }

    }


    private void postOrder(Node root) {
        if (root != null) {
            postOrder(root.left);
            postOrder(root.right);
            IO.print(root.data + " ");
        }

    }

    public boolean search(Node root, int key) {
        if (root == null) {
            return false;
        }
        if (root.data == key) {
            return true;
        } else {
            if (key > root.data) {
                return search(root.right, key);
            } else {
                return search(root.left, key);
            }
        }
    }

    public Node delete(Node root, int val) {
        if (root.data > val) {
            root.left =  delete(root.left, val);
        } else if (root.data < val) {
            root.right =  delete(root.right, val);
        } else {
            // case 1, leaf node to be delete
            if (root.left == null && root.right == null) {
                return null;
            }

            // case 2 delete node with one child (might be on the left or right we dont
            // know)
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // case 3 deleteing node with 2 child (find the inroder successor & repalce it
            // with node to be delete)
            // inorder successor is always at left most node of right subtree of node to be
            // deleted
            Node IS = inOrderSuccessor(root.right);
            root.data = IS.data;
            root.right = delete(root.right, IS.data);// once inorder successor node is replaced with deleted node we
                                                     // need to remove/delete inorder successor node from right sub
                                                     // stree
           
        }
         return  root;
        
    }

    private Node inOrderSuccessor(Node root) {
        if (root.left == null) {
            return root;
        }

        return inOrderSuccessor(root.left);
    }

    
    private void printInRange(Node root, int in, int out) {
        if(root==null){
            return ;
        }
        if(root.data>=in&&root.data<=out){
            printInRange(root.left, in, out);
            IO.print(root.data + " ");
            printInRange(root.right, in, out);
        }
        else if(root.data<out){
            printInRange(root.right, in, out);
        }
        else{
             printInRange(root.left, in, out);
        }

    }
    private void rootToLeafPath(Node root, ArrayList<Integer> path ) {
       if(root==null){
        return;
       }
       path.add(root.data);
       //leaf node reached print
       if(root.left==null && root.right==null){
         printPath(path);
       }else {//non leaf node
            
            rootToLeafPath(root.left, path);
            rootToLeafPath(root.right, path);
       }
        path.remove(path.size()-1);
       
    }

    private void printPath(ArrayList<Integer> path) {
        for(Integer node: path){
            IO.print(node+"->");
        }
        IO.println();
    }



    public static void main(String[] args) {
        BSTree tree = new BSTree();
        Node root = null;
       root = tree.insert(root, 5);
        root = tree.insert(root, 1);
        root = tree.insert(root,3);
        root = tree.insert(root,4);
        root = tree.insert(root,2);
        root = tree.insert(root,7);
        root = tree.insert(root,8);
        tree.inOrder(root);
        IO.println();
        tree.postOrder(root);
        IO.println();
        tree.preOrder(root);
        int key = 8;
        IO.println();
        IO.println("Is " + key + " present is tree " + tree.search(root, key));
        root = tree.delete(root, 4);
        tree.inOrder(root);
        IO.println();
        int in=3, out=8;
        tree.printInRange(root, in, out);
        IO.println();
        tree.rootToLeafPath(root, new ArrayList<Integer>());


    }



    




}
