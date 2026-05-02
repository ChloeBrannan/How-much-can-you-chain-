package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {
    @Test
    public void testList() {
        App list = new App();

        Link gold = new Link("Gold");
        Node nodeOne = new Node(gold);
        list.setHead(nodeOne);

        Link silver = new Link("Silver");
        Node nodeTwo = new Node(silver, nodeOne);

        Link bronze = new Link("Bronze");
        Node nodeThree = new Node(bronze, nodeTwo);

        Node retrievedTwo = nodeOne.next();
        Node retrievedThree = nodeTwo.next();

        assertNotNull(retrievedTwo);
        assertEquals("Silver", retrievedTwo.data.getMaterial());
        assertEquals("Bronze", retrievedThree.data.getMaterial());

        list.showAll();
    }
}