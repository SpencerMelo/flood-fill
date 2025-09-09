package com.org.ds.floodfill.structure;

public class Stack<T> {

    private Node<T> top;

    public Stack() {
        top = null;
    }

    public void push(T value) {
        Node<T> node = new Node<T>(value);
        node.next = top;
        top = node;
    }

    public T pop() {
        if (top == null) return null;

        T value = top.value;
        top = top.next;
        return value;
    }

    public void clear() {
        top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }
}
