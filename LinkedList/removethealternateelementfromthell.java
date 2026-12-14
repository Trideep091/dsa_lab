package github_dsa_lab.LinkedList;
class Node{
    int val;
    Node next;
}
public class removethealternateelementfromthell {
    public static void main(String[] args) {
        Node head=createUsingRecursion(1,10);
        head=removealternate(head);
        print(head);
    }
    static void print(Node head){
        if (head==null) {
            return;
        }
        System.out.println(head.val);
        print(head.next);
    }
    static Node removealternate(Node nst){
        Node temp=nst;
        while (temp!=null && temp.next!=null) {
            temp.next=temp.next.next;
            temp=temp.next;
        }
        return nst;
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
