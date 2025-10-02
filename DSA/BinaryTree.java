import java.util.*;

class Node{
    int data;
    Node left, right;

    Node( int value){
        data=value;
        left=right=null;
    }
}

public class BinaryTree{
    Node root;

    BinaryTree(int data){
        root = new Node(data);
    }

    BinaryTree(){
        root = null;
    }

    void inorder(Node node){
        if (node !=null){
            inorder(node.left);
            System.out.print(" "+node.data);
            inorder(node.right);
        }
    }

    void preorder(Node node){
        if (node !=null){
            System.out.print(" "+node.data);
            preorder(node.left);
            preorder(node.right);
        }
    }

    void postorder(Node node){
        if (node !=null){
            postorder(node.left);
            postorder(node.right);
            System.out.print(" "+node.data);
        }
    }


    public static void main(String[] args){
        BinaryTree tree = new BinaryTree();

        tree.root= new Node(1);
        tree.root.left= new Node(2);
        tree.root.right= new Node(3);
        tree.root.left.left= new Node(4);
        tree.root.left.right= new Node(5);
        tree.root.right.left= new Node(6);
        tree.root.right.right= new Node(7);

        System.out.println("Inorder");
        tree.inorder(tree.root);
        System.out.println();

        System.out.println("Preorder");
        tree.preorder(tree.root);
        System.out.println();

        System.out.println("Postorder");
        tree.postorder(tree.root);
        System.out.println();
    }




    
}