package github_dsa_lab.LinkedList;
class Node {
  int val;
  Node next;
}
public class removefromtop {
    public static void main(String[] args) {
        Node head = createUsingRecusion(1, 10);
        head=removetop(head);
        print(head);
    }
    static void print(Node head){
        if (head==null) {
            return;
        }
        System.out.print(head.val+" ");
        print(head.next);
    }
    static Node removetop(Node head){
        head=head.next;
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
