package github_dsa_lab.LinkedList;

class Node{
    int val;
    Node next;
}
public class countnumberofelementsdivby2 {
    public static void main(String[] args) {
        Node head=createUsingReucursion(1,20);
        int n=divbytwo(head);
        System.out.println(n);
    }
    static int divbytwo(Node head){
        int c=0;
        Node temp=head;
        while (temp!=null) {
            if (temp.val%2==0) {
                c++;
            }
            temp=temp.next;
        }
        return c;
    }
    static Node createUsingReucursion(int i, int n) {
      if (i > n) {
        return null;
      }
      Node node =new Node();
      node.val = i;
      node.next = createUsingReucursion(i + 1, n);
      return node;
    }
    
}
