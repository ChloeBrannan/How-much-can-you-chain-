package org.example;

public class Node {
    public Link data;
    public Node child;

    public Node(Link data) {
        this.data = data;
        this.child = null;
    }

    public Node(Link data, Node parent) {
        this.data = data;
        if (parent != null) {
            parent.child = this;
        }
    }

    public Node next() {
        return this.child;
    }
}