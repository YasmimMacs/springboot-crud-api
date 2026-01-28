package com.futureit.api.repository;

import com.futureit.api.model.Client;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ClientRepository {
    
    private final Map<Long, Client> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Client save(Client client) {
        if (client.getId() == null) {
            client.setId(idGenerator.getAndIncrement());
            client.setCreatedAt(java.time.LocalDateTime.now());
        }
        client.setUpdatedAt(java.time.LocalDateTime.now());
        storage.put(client.getId(), client);
        return client;
    }

    public Optional<Client> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<Client> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Long id) {
        storage.remove(id);
    }

    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }
}
