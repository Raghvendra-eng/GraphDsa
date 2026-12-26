package com.rv.bytebytego.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SerializeDeserialiseTreeTest {

    SerializeDeserialiseTree obj = new SerializeDeserialiseTree();

    @Test
    public void test() {
        Node head = new Node(5);
        head.left = new Node(9);
        head.right = new Node(3);
        head.left.left = new Node(2);
        head.right.left = new Node(4);
        head.right.right = new Node(7);
        head.left.left.left = new Node(11);
        head.right.left.right = new Node(6);
        String str = obj.serialize(head);
        Node node = obj.deserialize(str);
        assertEquals(str, obj.serialize(node));
    }

}