package com.umg.primer_parcial_progra_3.model;

public class Node {
    private QueueItem data;
    private Node next;

    public Node(QueueItem data) {
        this.data = data;
        this.next = null;
    }

    public QueueItem getData() { return data; }
    public void setData(QueueItem data) { this.data = data; }

    public Node getNext() { return next; }
    public void setNext(Node next) { this.next = next; }
}
