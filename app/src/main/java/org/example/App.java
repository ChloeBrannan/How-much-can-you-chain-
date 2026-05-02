package org.example;

public class App {
    private Node head;

    public static void main(String[] args) {
        App myApp = new App();

        Link gold = new Link("Gold");
        Node nodeOne = new Node(gold);
        myApp.setHead(nodeOne);

        Link silver = new Link("Silver");
        new Node(silver, nodeOne);

        myApp.showAll();
    }

    public void setHead(Node n) {
        this.head = n;
    }

    public void showAll() {
        Node curr = head;
        while (curr != null) {
            System.out.println("Material: " + curr.data.getMaterial());
            curr = curr.next();
        }
    }
}