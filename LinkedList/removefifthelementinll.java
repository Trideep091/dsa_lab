package github_dsa_lab.LinkedList;
class Node{
    int val;
    Node next;
}
public class removefifthelementinll {
    public static void main(String[] args) {
        Node head=createUsingRecusion(1,10);
        head=removefith(head,5);
        printusingrecursion(head);
    }
    static Node removefith(Node head, int num){
        if (head==null||num<=0) {
            return head;
        }
        if (num==1) {
            return head.next;
        }
        Node temp=head;
        for (int i = 1; i < num-1; i++) {
            if (temp==null || temp.next==null) {
                return head;
            }
            temp=temp.next;
        }
        if (temp.next==null) {
            return head;
        }
        temp.next=temp.next.next;
        return head;

    }
    static void printusingrecursion(Node head){
        if (head==null) {
            return;
        }
        System.out.print(head.val+" ");
        printusingrecursion(head.next);
    }
    static Node createUsingRecusion(int i, int j){
        if (i>j) {
            return null;
        }
        Node node=new Node();
        node.val=i;
        node.next=createUsingRecusion(i+1,j);
        return node;
    }
}
