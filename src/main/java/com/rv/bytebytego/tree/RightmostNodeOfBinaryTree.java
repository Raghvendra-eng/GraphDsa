package com.rv.bytebytego.tree;

import java.util.*;

public class RightmostNodeOfBinaryTree {
    record NodePair(Node node, int level) {}
    public int[] solve(Node head) {
        List<Integer> ans = new ArrayList<>();
        Queue<NodePair> q = new ArrayDeque<>();
        q.offer(new NodePair(head, 0));

        while (!q.isEmpty()) {
            NodePair top = q.poll();
            if(ans.size() < (top.level()+1)) {
                ans.add(top.node.value);
            } else {
                ans.set(top.level(), top.node().value);
            }
            if (top.node().left != null)
                q.add(new NodePair(top.node().left, top.level()+1));
            if (top.node().right != null)
                q.add(new NodePair(top.node().right, top.level()+1));
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}
