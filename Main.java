class Node {
    int val;
    Node next;
    Node prev;
}

public class Main {
  static void insertEnd(Node head){
    Node tail = null;
    Node temp = head;
    while(temp.next!=null){
      tail = temp; temp = temp.next;
    }
    Node newNode = new Node();
    newNode.next = null; newNode.prev = null;
    tail.next = newNode;
    newNode.prev = tail;
  }

    static Node insertBeg(Node head) {
        Node newNode = new Node();
        newNode.val = 999;
        newNode.next = head;
        newNode.prev = null;

        if (head != null) {
            head.prev = newNode;
        }
        return newNode;
    }

    static void printForward(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val + "<->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    static void printBackward(Node head) {
        if (head == null) {
            System.out.println("null");
            return;
        }

        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }

        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.val + "<->");
            temp = temp.prev;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node head = null;
        Node prev = null;

        for (int i = 1; i <= 5; i++) {
            Node newNode = new Node();
            newNode.val = i * 10;
            newNode.prev = prev;

            if (head == null) {
                head = newNode;
            } else {
                prev.next = newNode;
                newNode.prev = prev;
            }
            prev = newNode;
        }
        
        head = insertBeg(head);
        printForward(head);
        printBackward(head);
    }
}
