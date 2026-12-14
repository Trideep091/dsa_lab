package github_dsa_lab.LinkedList;
class Node {
  int val;
  Node next;
}
public class removefromtheend {
    public static void main(String[] args) {
        Node head = createUsingRecusion(1, 10);
        head=removeend(head);
        print(head);
    }
    static void print(Node head){
        if (head==null) {
            return;
        }
        System.out.print(head.val+" ");
        print(head.next);
    }
    static Node removeend(Node head){
        if (head==null || head.next==null) {
            return null;
        }
        Node curr=head,prev=null;
        while (curr.next!=null) {
            prev=curr;
            curr=curr.next;
        }
        prev.next=null;
        return head;
    }
    static Node createUsingRecusion(int i, int n) {
      if (i > n) {
        return null;
      }
      Node node = new Node();
      node.val = i;
      node.next = createUsingRecusion(i + 1, n);
      return node;
    }
}
