package Singly;

public class Node {
    Object data;
    Node next;

    Node() {
    }

    Node(Object data) {
        this.data = data;
    }

    Node(Object data, Node next) {
        this.data = data;
        this.next = next;
    }
}