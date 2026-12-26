package com.rv.bytebytego.tree;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class SerializeDeserialiseTree {
    private String serializedString = "";
    private Node head = null;
    public String serialize(Node head) {
        serializedString = "";
        serializeHelper(head);
        return serializedString;
    }

    private void serializeHelper(Node head) {
        if(serializedString.length() != 0) serializedString += ",";

        if (head == null) {
            serializedString += "#";
            return;
        }
        serializedString += head.value;
        serializeHelper(head.left);
        serializeHelper(head.right);
    }

    public Node deserialize(String serializedString) {
        Queue<String> queue = new LinkedList<>(List.of(serializedString.split(",")));
        head = null;
        deserializeHelper(queue);
        return head;
    }

    private Node deserializeHelper(Queue<String> queue) {
        if (queue.isEmpty()) return null;
        String str = queue.poll();
        if ("#".equals(str)) return null;
        Node node = new Node(Integer.parseInt(str));
        if (head == null) head = node;
        node.left = deserializeHelper(queue);
        node.right = deserializeHelper(queue);
        return node;
    }
}
