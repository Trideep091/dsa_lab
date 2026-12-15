package github_dsa_lab.DoublyLinkedList;
class Node {
    public int data;
    public Node next;
    public Node prev;

    public Node(int val) {
        data = val;
        next = null;
        prev = null;
    }
}; 
class FindPairswithaSumaSortedDLL {
    public ArrayList<ArrayList<Integer>> givenSumPairs(Node head, int target) {
        // code here
        ArrayList<ArrayList<Integer>> ans=new ArrayList<ArrayList<Integer>>();
        Node left=head;
        Node right=head;
        while(right != null && right.next != null){
            right=right.next;
        }
        while(left != null && right != null && left != right && left.data < right.data){
            int sum=left.data+right.data;
            if(sum==target){
                ArrayList<Integer> pair=new ArrayList<>();
                pair.add(left.data);
                pair.add(right.data);
                
                ans.add(pair);
                
                left=left.next;
                right=right.prev;
            }
            else if(sum<target){
                left=left.next;
            }
            else{
                right=right.prev;
            }
        }
        return ans;
    }
}
