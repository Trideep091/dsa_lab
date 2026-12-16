package github_dsa_lab.circularLL;
class Node{
    int val;
    Node next;
    Node prev;
}
public class insertNodeatBeg {
    static Node createCLL() {
    Node head = null, prev = null;

    for (int i = 0; i < 5; i++) {
        Node newNode = new Node();
        newNode.val = i * 10;
        newNode.next = null;

        if (head == null) {
            head = newNode;
        }

        if (prev != null) {
            prev.next = newNode;
        }
        prev.next = head;
        prev = newNode;
    }
    return head;
    }

    public static Node InsertTop(Node head, int n){
        Node newNode = new Node();
        newNode.val=n;
        if (head==null) {
            newNode.next=newNode;
            return newNode;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        newNode.next=head;
        temp.next=newNode;
        head=newNode;
        return head;

    }

    public static Node InsertEnd(Node head,int n){
        Node newnNode=new Node();
        newnNode.val=n;
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnNode;
        newnNode.next=head;
        return head;
    }

    //     public static void main(String[] args) {
    //     Node main=createCLL();
    //     main=InsertTop(main,24);
    //     main=InsertEnd(main, 38);
    //     Node temp=main;
    //     while(temp!=null){
    //         System.out.print(temp.val+"<->");
    //         temp=temp.next;
    //     }
    // }
}
