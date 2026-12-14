package github_dsa_lab.LinkedList;
class Node{
        int val;
        Node next;
    }
public class findmaxelementofll {
    public static void main(String[] args) {
        Node head=createUsingReucursion(1,20);
        int n=findingmax(head);
        System.out.println(n);
    }
    static int findingmax(Node head){
        int max=head.val;
        Node temp=head;
        while(temp!=null){
            if (temp.val>max) {
                max=temp.val;
            }
            temp=temp.next;
        }
        return max;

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
