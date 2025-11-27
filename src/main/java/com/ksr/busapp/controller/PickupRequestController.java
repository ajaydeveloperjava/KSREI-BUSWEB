package com.ksr.busapp.controller;

import com.ksr.busapp.model.PickupRequest;
import com.ksr.busapp.service.PickupRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5500")
@RestController
@RequestMapping("/pickup")
public class PickupRequestController {

    @Autowired
    private PickupRequestService service;

    // CREATE REQUEST
    @PostMapping("/create")
    public PickupRequest createRequest(@RequestBody PickupRequest request) {
        return service.createRequest(request);
    }

    // GET ALL REQUESTS
    @GetMapping("/all")
    public List<PickupRequest> getAllRequests() {
        return service.getAllRequests();
    }

    // UPDATE STATUS
    @PutMapping("/status/{id}")
    public PickupRequest updateStatus(@PathVariable int id, @RequestParam String status) {
        return service.updateStatus(id, status);
    }

    // DELETE REQUEST
    @DeleteMapping("/delete/{id}")
    public String deleteRequest(@PathVariable int id) {
        service.deleteRequest(id);
        return "Request deleted successfully";
    }
}
