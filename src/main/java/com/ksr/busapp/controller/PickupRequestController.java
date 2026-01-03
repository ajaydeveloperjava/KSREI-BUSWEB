package com.ksr.busapp.controller;

import com.ksr.busapp.model.PickupRequest;
import com.ksr.busapp.service.PickupRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pickup")
@CrossOrigin("*")
public class PickupRequestController {

    @Autowired
    private PickupRequestService service;

    @PostMapping("/create")
    public PickupRequest create(@RequestBody PickupRequest request) {
        return service.create(request);
    }

    @GetMapping("/all")
    public List<PickupRequest> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public PickupRequest getOne(@PathVariable int id) {
        return service.getById(id);
    }

    @PutMapping("/status/{id}")
    public PickupRequest updateStatus(
            @PathVariable int id,
            @RequestParam String status) {
        return service.updateStatus(id, status);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}
