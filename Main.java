class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
    }
}

public class Main {

    static Node insertAfterK(Node head, int k) {
        if (head == null || k <= 0) return head;

        Node current = head;
        for (int index = 1; current != null && index < k; index++) {
            current = current.next;
        }
        if (current == null) return head;

        Node inserted = new Node(999);
        inserted.prev = current;
        inserted.next = current.next;
        if (current.next != null) current.next.prev = inserted;
        current.next = inserted;
        return head;
    }

    static Node deleteAfterK(Node head, int k) {
        if (head == null || k < 0) return head;
        if (k == 0) {
            Node newHead = head.next;
            if (newHead != null) newHead.prev = null;
            return newHead;
        }

        Node current = head;
        for (int index = 1; current != null && index < k; index++) {
            current = current.next;
        }
        if (current == null || current.next == null) return head;

        Node removed = current.next;
        current.next = removed.next;
        if (removed.next != null) removed.next.prev = current;
        return head;
    }

    static boolean checkpal(Node head) {
        if (head == null) return true;
        Node left = head;
        Node right = head;
        while (right.next != null) right = right.next;

        while (left != right && left.prev != right) {
            if (left.val != right.val) return false;
            left = left.next;
            right = right.prev;
        }
        return true;
    }

    static boolean targetSum(Node head, int target) {
        if (head == null) return false;
        Node left = head;
        Node right = head;
        while (right.next != null) right = right.next;

        while (left != right && left.prev != right) {
            int sum = left.val + right.val;
            if (sum == target) return true;
            if (sum < target) left = left.next;
            else right = right.prev;
        }
        return false;
    }

    static Node reverseDL(Node head) {
        Node current = head;
        Node newHead = null;
        while (current != null) {
            Node next = current.next;
            current.next = current.prev;
            current.prev = next;
            newHead = current;
            current = next;
        }
        return newHead;
    }

    static Node createList(int... values) {
        Node head = null;
        Node tail = null;
        for (int value : values) {
            Node node = new Node(value);
            if (tail == null) {
                head = node;
            } else {
                tail.next = node;
                node.prev = tail;
            }
            tail = node;
        }
        return head;
    }

    static void printList(Node head) {
        for (Node current = head; current != null; current = current.next) {
            System.out.print(current.val);
            if (current.next != null)
             System.out.print(" <-> ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node head = createList(1, 2, 3, 4, 5);
        System.out.println();
        printList(head);
        
        System.out.println( targetSum(head, 6));
        head = insertAfterK(head, 2);
        System.out.println();
        printList(head);

        head = deleteAfterK(head, 2);
        System.out.println();
        printList(head);

        head = reverseDL(head);
        System.out.println();
        printList(head);

        Node palindrome = createList(1, 2, 3, 2, 1);
        System.out.println(checkpal(palindrome));
    }
}
