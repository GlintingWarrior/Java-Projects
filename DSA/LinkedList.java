class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next= null;
    }
}

public class LinkedList{
    Node head;
    void insert(int data){
        Node newnode= new Node(data);

        if (head ==null){
            head =newnode;
            return;
        }

        Node temp = head;
        while (temp.next !=null){
            temp = temp.next;
        }
        temp.next = newnode;
    }

    void display(){
        Node temp =head;
        while(temp!=null){
            System.out.print(temp.data+" ->");
            temp=temp.next;
        }
        System.out.println("NULL");

    }
    void delete(int value){
        if(head==null) return;
        if (head.data ==value){
            head=head.next;
            return;
        }
        Node curr = head;
        while(curr.net!=null && curr.next.data !=value){
            curr=curr.next;
        }
    }

    boolean search(int value){
        Node temp= head;
        while (temp!=null){
            if (temp.data==value)
                return true;
            temp = temp.next;
        }
        return false;
    }

    public static void main (String args[]){
        LinkedList list=new LinkedList();
        list.insert(10);
        list.insert(30);
        list.insert(100);

        System.out.print("LinkedList: ");
        list.display();

        list.delete(20);
        System.out.print("After Deletion: ");
        list.display();

        System.out.println("is 20 in list"+list.search(20));
        System.out.println("is 20 in list"+list.search(30));
    }

}