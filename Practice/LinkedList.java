//import java.util.ArrayList;

class LinkedList {
    static Node root;

    static class Node {
        int data;
        Node next;

        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    static int front() {
        return root.data;
    }

    public static void main(String[] args) {
        root = new Node(4, null);
        System.out.println(front());
    }
}