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
    prev.next = head;

    return head;
}
public static boolean checkCLL(Node head){
    Node fast=head;
    Node slow=head;
    while(fast!=null && fast.next!=null){
        fast=fast.next.next;
        slow=slow.next;
        if(fast==slow){
            return true;
        }
    }
    return false;

}
public static void main(String[] args) {
        Node head=createCLL();
        boolean ans=checkCLL(head);
        System.out.println(ans);
    }
}