package com.umg.primer_parcial_progra_3.repository;

import com.umg.primer_parcial_progra_3.model.Node;
import com.umg.primer_parcial_progra_3.model.QueueItem;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class QueueRepository {
    private Node head;
    private Node tail;
    private int size;

    public QueueRepository() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Enqueue: add to the rear (tail)
    public void enqueue(QueueItem item) {
        Node newNode = new Node(item);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    // Dequeue: remove from the front (head)
    public QueueItem dequeue() {
        if (isEmpty()) {
            return null; // or throw an exception
        }
        QueueItem item = head.getData();
        head = head.getNext();
        
        if (head == null) {
            tail = null;
        }
        size--;
        return item;
    }

    // Front: look at the front element without removing
    public QueueItem front() {
        if (isEmpty()) {
            return null;
        }
        return head.getData();
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int getSize() {
        return size;
    }

    // Utility to get all items as list (for debugging/listing endpoint)
    public List<QueueItem> getList() {
        List<QueueItem> list = new ArrayList<>();
        Node current = head;
        while (current != null) {
            list.add(current.getData());
            current = current.getNext();
        }
        return list;
    }
}
