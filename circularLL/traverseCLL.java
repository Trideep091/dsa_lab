package github_dsa_lab.circularLL;
class Node{
    int val;
    Node next;
    Node prev;
}
public class traverseCLL {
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

        prev = newNode;
    }

    // Connect last node to head
    prev.next = head;

    return head;
}
    public static void traverse(Node head){
        if(head==null){
            return;
        }
        Node slow=head;
        Node fast=head;
        do{
            System.out.print(slow.val+" ");
            slow=slow.next;
            fast=fast.next.next;
        }while(slow!=fast);
        
    }
    public static void main(String[] args) {
        Node head=createCLL();
        traverse(head);
    }
}
