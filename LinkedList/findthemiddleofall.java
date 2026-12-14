package github_dsa_lab.LinkedList;
class Node{
    int val;
    Node next;
    Node(){this.val=0;this.next=null;}
    Node(int val){this.val=val; this.next=null;}

    
}
public class findthemiddleofall {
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
    }
    static Node findmiddle(Node head){
        //counting the number of nodes
        int count=0;
        Node ptr=head;
        while(ptr!=null){
            count++;
            ptr=ptr.next;
        }

        //finding count/2 node
        int cnt=0;
        ptr=head;
        while(cnt<count/2){
            cnt++;
            ptr=ptr.next;
        }
        return ptr;
    }
    // by hare and tortoise method
    static Node fastslow(Node head){
        Node fast=head;
        Node slow=head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;
    }
    // static Node createUsingRecusion(int i, int n) {
    //   if (i > n) {
    //     return null;
    //   }
    //   Node node = new Node();
    //   node.val = i;
    //   node.next = createUsingRecusion(i + 1, n);
    //   return node;
    // }
    // static void printUsingRecursion(Node node) {
    //   if (node == null) {
    //     return ;
    //   }
    //   System.out.print(node.val + " ");
    //   printUsingRecursion(node.next);
    // }
}
