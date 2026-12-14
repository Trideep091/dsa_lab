package github_dsa_lab.LinkedList;

class Node {
  int val;
  Node next;
}
public class addingelementatthetop {
    public static void main(String[] args) {
      Node head = createUsingRecusion(1, 10);
      head=addTop(23, head);
      printUsingRecursion(head);
    }

    static Node addTop(int val,Node head){
        Node node=new Node();
        node.val=val; 
        node.next=head;
        head=node;
        return head;
    }
    static void add(int val, Node head) {
      Node temp = head;
      while (temp.next != null) {
        temp = temp.next;
      }
      Node node = new Node();
      node.val = val;
      temp.next = node;
    }
    static Node createUsingRecusion(int i, int n) {
      if (i > n) {
        return null;
      }
      Node abc = new Node();
      abc.val = i;
      abc.next = createUsingRecusion(i + 1, n);
      return abc;
    }

    static Node createUsingLoop(int n) {
      Node head = null, prev = null;
      for (int i = 1 ; i <= n ; i++) {
        Node node = new Node();
        node.val = i;
        if (head == null) {
          head = node;
        } else {
          prev.next = node;
        }
        prev = node;
      }
      return head;
    }
    static void printUsingRecursion(Node node) {
      if (node == null) {
        return ;
      }
      System.out.print(node.val + " ");
      printUsingRecursion(node.next);
    }


    static void printUsingLoop(Node head) {
      Node temp = head;
      while (temp != null) {
        System.out.print(temp.val + " ");
        temp = temp.next;
      }
    }
}