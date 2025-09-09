package com.org.ds.floodfill.structure;

public class Queue<T> {

    private Node<T> first;
    private Node<T> last;

    public Queue() {
        first = null;
        last = null;
    }

    public void enqueue(T value) {
        Node<T> node = new Node<T>(value);

        if (last != null) {
            last.next = node;
        }

        last = node;

        if (first == null) {
            first = last;
        }
    }

    public T dequeue() {
        if (first == null) return null;

        Node<T> node = first;
        first = first.next;

        if (first == null) {
            last = null;
        }

        node.next = null;
        return node.value;
    }

    public void clear() {
        first = null;
        last = null;
    }

    public boolean isEmpty() {
        return first == null;
    }
}
