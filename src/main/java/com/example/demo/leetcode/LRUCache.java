package com.example.demo.leetcode;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache {

    class LNode{
        int value;
        int key;
        LNode pre,next;
        public LNode(){
        }
        public LNode(int key, int value) {
            this.value = value;
            this.key = key;
        }
    }

    private Map<Integer, LNode> map;
    private LNode head, tail;
    private int capacity;

    public LRUCache(int capacity) {
        map = new HashMap<>();
        head = new LNode();
        tail = new LNode();
        head.next = tail;
        tail.pre = head;
        this.capacity = capacity;
    }

    public int get(int key) {
        LNode node = map.get(key);
        if(node == null){
            return -1;
        }
        moveToHead(node);
        return node.value;
    }

    public void put(int key, int value) {
        LNode newNode = new LNode(key, value);
        LNode node = map.get(key);
        if(node == null){
            map.put(key, newNode);
            addToHead(newNode);
            if(map.size() > capacity){
                LNode temp = map.get(tail.pre.key);
                removeNode(temp);
                map.remove(temp.key);
            }
        } else {
            node.value = value;
            moveToHead(node);
        }
    }

    private void moveToHead(LNode node) {
        removeNode(node);
        addToHead(node);
    }

    private void addToHead(LNode node) {
        head.next.pre = node;
        node.next = head.next;
        head.next = node;
        node.pre = head;
    }

    private void removeNode(LNode node) {
        node.pre.next = node.next;
        node.next.pre = node.pre;
    }

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;

        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}
