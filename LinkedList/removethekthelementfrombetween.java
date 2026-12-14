package github_dsa_lab.LinkedList;
class Node{
    int val;
    Node next;
}
public class removethekthelementfrombetween {
    public static void main(String[] args) {
        Node head=createUsingRecursion(1,10);
        head=removekth(4,head);
        print(head);
    }
    static Node removekth(int k,Node head){
        if (head==null || k<=0) {
            return head;
        }
        if (k==1) {
            return head.next;
        }
        Node temp=head;
        for (int i = 0; i < k-1; i++) {
            if (temp==null || temp.next==null) {
                return head;
            }
            temp=temp.next;
        }
        temp.next=temp.next.next;
        return head;

    }

    static void print(Node head){
        if (head==null) {
            return;
        }
        System.out.print(head.val+" ");
        print(head.next);
    }
    static Node createUsingRecursion(int i, int j){
           if (i>j) {
            return null;
        }
        Node ll=new Node();
        ll.val=i;
        ll.next=createUsingRecursion(i+1, j);
        return ll;
    }
}
