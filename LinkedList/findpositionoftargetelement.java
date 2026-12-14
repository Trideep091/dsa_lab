package github_dsa_lab.LinkedList;

class Node{
    int val;
    Node next;
}
public class findpositionoftargetelement {
    public static void main(String[] args) {
        Node head=createUsingReucursion(1,20);
        int n=findposoftarget(head,17);
        System.out.println(n);
    }
    static int findposoftarget(Node head, int k){
        int idx=0;
        int n=0;
        Node temp=head;
        while (temp!=null) {

            if (temp.val==k) {
                n=idx;
                break;
            }
            idx++;
            temp=temp.next;
        }
        return n;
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
