package github_dsa_lab.DoublyLinkedList;
class Node{
    int val;
    Node next;
    Node prev;
}
public class checkingPalindromeDDL {
    static Node createDLL(){
        Node head=null;
        Node prev=null;
        for (int i = 0; i < 10; i++) {
            Node newNode=new Node();
            newNode.val=i*10;
            newNode.next=null;
            if (head==null) {
                head=newNode;
            }
            if (prev!=null) {
                prev.next=newNode;
            }
            newNode.prev=prev;
            prev=newNode;
        } 
        return head;
    }
    public static boolean checkPalindrome(Node head){
        if(head==null || head.next==null){
            return true;
        }
        Node left=head;
        Node right=head;
        while(right.next!=null){
            right=right.next;
        }
        while(left!=right && left.prev!=right){
            if (left.val!=right.val) {
                return false;
            }
            left=left.next;
            right=right.prev;
        }
        return true;

    }
    public static void main(String[] args) {
        Node head=createDLL();
        boolean ans=checkPalindrome(head);
        System.out.println(ans);
       
    }
}
