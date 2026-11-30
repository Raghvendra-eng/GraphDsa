package com.rv.bytebytego.linklist;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlattenMultiLevelListTest {
    FlattenMultiLevelList obj = new FlattenMultiLevelList();
    @Test
    void solve() {
        FlattenMultiLevelList.Node node = new FlattenMultiLevelList.Node(1);
        node.next = new FlattenMultiLevelList.Node(2);
        node.next.next = new FlattenMultiLevelList.Node(3);
        node.next.next.next = new FlattenMultiLevelList.Node(4);
        node.next.next.next.next = new FlattenMultiLevelList.Node(5);

        node.next.child = new FlattenMultiLevelList.Node(6);
        node.next.child.next = new FlattenMultiLevelList.Node(7);
        node.next.child.next.child = new FlattenMultiLevelList.Node(10);

        FlattenMultiLevelList.Node ptr = node.next.next.next;

        ptr.child = new FlattenMultiLevelList.Node(8);
        ptr.child.next = new FlattenMultiLevelList.Node(9);
        ptr.child.child = new FlattenMultiLevelList.Node(11);

        obj.solve(node);

        ptr = node;
        int count = 1;
        while (ptr != null) {
            assertEquals(count, ptr.value);
            count++;
            ptr = ptr.next;
        }
    }

    @Test
    void solve1() {
        FlattenMultiLevelList.Node node = new FlattenMultiLevelList.Node(1);
        node.next = new FlattenMultiLevelList.Node(2);
        node.next.next = new FlattenMultiLevelList.Node(3);
        node.next.next.next = new FlattenMultiLevelList.Node(4);
        node.next.next.next.next = new FlattenMultiLevelList.Node(5);

        node.next.child = new FlattenMultiLevelList.Node(6);
        node.next.child.next = new FlattenMultiLevelList.Node(7);
        node.next.child.next.child = new FlattenMultiLevelList.Node(10);

        FlattenMultiLevelList.Node ptr = node.next.next.next;

        ptr.child = new FlattenMultiLevelList.Node(8);
        ptr.child.next = new FlattenMultiLevelList.Node(9);
        ptr.child.child = new FlattenMultiLevelList.Node(11);

        obj.solve1(node);

        ptr = node;
        int count = 1;
        while (ptr != null) {
            assertEquals(count, ptr.value);
            count++;
            ptr = ptr.next;
        }
    }
}