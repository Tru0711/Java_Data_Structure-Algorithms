
public class linkl1 {
    public static class Node{
    int data;
    Node next;
    public Node(int data){
        this.data = data;
        this.next = null;
       }
    }
    public static Node head;
    public static Node tail;
    public void addfirst(int data){
        // create new node
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }

        // add new node to head
        newNode.next = head;

        // give head to newnode
        head = newNode;
    }
    public void addlast(int data){
        Node newNode = new Node(data);
     /*    Node currNode = head;
        if(head == null){
            currNode = head;
        }
        
        while(currNode.next!= null){
            currNode = currNode.next;
        }
        currNode.next= newNode;
        */
        tail.next = newNode;
        tail = newNode;
    }
    public void removeFirst(){
        if(head == null){
            System.out.println("LL is empty");
        }
        head = head.next;
    }
    public void removeLast(){
        Node secondLast = head;
        Node lastNode = head.next;
        while(lastNode.next != null){
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }
        secondLast.next = null;
    }
    public int itrSearch(int key){
        Node temp = head;
        int i = 0;
        while(temp != null){
            if(temp.data == key){
                return i;
            }
            temp = temp.next;
            i++;

        }
        return -1;
    }
    public int helper(Node head , int key){
        int idx=0;
        if(head==null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }
        helper(head.next, key);
        if(idx == -1){
            return -1;
        }
        return idx+1;
    }
    public int recSearch(Node head, int key){
        return helper(head, key);
    }

    public void printList(){
        Node currNode = head;
        if(head==null){
              head = tail = currNode;
        }
        while(currNode != null){
            System.out.print(currNode.data +" -> ");
            currNode = currNode.next;
        }
        System.out.println("Null");
       
    }
    public static void main(String[] args) {
        linkl1 ll = new linkl1();
        ll.addfirst(1);
        ll.addfirst(3);
        ll.addfirst(5);
        ll.addfirst(7);
        ll.printList();
        ll.addlast(18);
        ll.addlast(19);
        ll.printList();
        ll.removeFirst();
        ll.printList();
        ll.removeLast();
        ll.printList();
       
         System.out.print(ll.itrSearch(18));
    
        
    }

}
