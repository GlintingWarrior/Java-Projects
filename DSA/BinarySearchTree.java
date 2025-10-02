class BinarySearchTree{
    class Node{
        int data;
        Node left, right;

        Node( int value){
            data=value;
            left=right=null;
        }
    }


    Node root;

    BinarySearchTree(){
        root=null;
    }

    void insert(int key){
        root=insertRec(root,key);
    }

    Node insertRec(Node root,int key){
        if(root ==null){
            root == new Node(key);
            return root;
        }

        if (key< root.key){
            root.left=insertRec(root.left,key);
        }
        else if (key>root.key){
            root.right=insertRec(root.right,key);
        }
        return root;
    }

    void delete(int key){
        root=deleteRec(root,key);
    }

    Node deleteRec (Node root,int key){
        if(root ==null)
        return root;

        if (key< root.key){
            root.left=deleteRec(root.left,key);
        }
        else if (key>root.key){
            root.right=deleteRec(root.right,key);
        }
        else{
            if (root.left==null)
            return root.right;
            else if(root.right==null)
            return root.left;
        }
        
        root.key=minValue(root.right);

        root.right=deleteRec(root.right,root.key);
    }

}