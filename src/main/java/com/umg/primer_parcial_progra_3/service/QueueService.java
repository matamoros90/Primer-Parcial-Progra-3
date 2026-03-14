package com.umg.primer_parcial_progra_3.service;

import com.umg.primer_parcial_progra_3.model.QueueItem;
import com.umg.primer_parcial_progra_3.repository.QueueRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QueueService {
    private final QueueRepository repository;

    public QueueService(QueueRepository repository) {
        this.repository = repository;
    }

    public QueueItem enqueue(QueueItem item) {
        if (item.getTitle() == null || item.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("El título de la tarea es obligatorio");
        }
        item.setTitle(item.getTitle().trim());
        repository.enqueue(item);
        return item;
    }

    public QueueItem dequeue() {
        QueueItem item = repository.dequeue();
        if (item == null) {
            throw new IllegalStateException("La cola está vacía");
        }
        return item;
    }

    public QueueItem front() {
        QueueItem item = repository.front();
        if (item == null) {
            throw new IllegalStateException("La cola está vacía");
        }
        return item;
    }

    public List<QueueItem> getAll() {
        return repository.getList();
    }
}
