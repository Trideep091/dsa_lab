package github_dsa_lab.LinkedList;

public class detectcycleinll {
  static class Node{
    int val;
    Node next;
    Node(){this.val=0;this.next=null;}
    Node(int val){this.val=val; this.next=null;}

    
}
    public static void main(String[] args) {
      //Node head = createUsingRecusion(1, 10);
      //removemiddle(head);
      //printUsingRecursion(head);
      Node head = new Node(1); Node tail=head;
      for(int i=0;i<10;i++){
        Node newNode=new Node(i);
        tail.next=newNode;
        tail=newNode;
      }
      tail.next=head.next.next;
      boolean ans=detectcycle(head);
      if (ans) {
        System.out.println("Cycle detected");
      }
      else{
        System.out.println("Cycle not detected");
      }
    }

    // by hare and tortoise method
    static boolean detectcycle(Node head){
      Node slow=head;
      Node fast=head;
      while (fast!=null && fast.next!=null) {
        slow=slow.next;
        fast=fast.next.next;
        if (slow==fast) {
          return true;
        }
      }
      return false;
    }

}
