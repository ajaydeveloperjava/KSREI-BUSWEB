package com.ksr.busapp.service;

import com.ksr.busapp.model.PickupRequest;
import com.ksr.busapp.repository.PickupRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PickupRequestService {

    @Autowired
    private PickupRequestRepository repo;

    public PickupRequest create(PickupRequest request) {
        request.setStatus("PENDING");
        request.setRequestTime(LocalDateTime.now().toString());
        return repo.save(request);
    }

    public List<PickupRequest> getAll() {
        return repo.findAll();
    }

    public PickupRequest getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
    }

    public PickupRequest updateStatus(int id, String status) {
        PickupRequest request = getById(id);
        request.setStatus(status);
        return repo.save(request);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}
