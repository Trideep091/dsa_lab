package github_dsa_lab.LinkedList;
class Node{
    int val;
    Node next;
}
public class program2 {
    public static void main(String[] args) {
        Node node1=new Node();
        Node node2=new Node();
        Node node3=new Node();
        Node node4=new Node();

        node1.val=1;
        node2.val=2;
        node3.val=3;
        node4.val=4;

        node1.next=node2;
        node2.next=node3;
        node3.next=node4;
        
        Node head=node1;
        Node temp=head;

        while (temp!=null) {
            System.out.println(temp.val);
            temp=temp.next;
        }
    }
}
