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

    @Autowired
    private SmsService smsService;

    @Autowired
    private VoiceCallService voiceCallService; // ✅ Added VoiceCallService

    public PickupRequest createRequest(PickupRequest request) {
        request.setStatus("PENDING");
        request.setRequestTime(LocalDateTime.now().toString());

        PickupRequest saved = repo.save(request);

        String driverNumber = request.getDriverPhoneNumber();

        if (driverNumber != null && !driverNumber.trim().isEmpty()) {

            String msg =
                    "🚐 *NEW PICKUP REQUEST*\n" +
                            "Name: " + request.getName() + "\n" +
                            "Location: " + request.getLocation() + "\n" +
                            "People: " + request.getPeopleCount() + "\n" +
                            "Purpose: " + request.getPurpose() + "\n\n" +
                            "Please pickup immediately.";

            // Send SMS
            boolean smsSent = smsService.sendSms(driverNumber, msg);

            // Make Voice Call
            boolean callMade = voiceCallService.makeCall(driverNumber);

            System.out.println("✅ SMS sent: " + smsSent + " | 📞 Call made: " + callMade);
        }

        return saved;
    }

    public List<PickupRequest> getAllRequests() {
        return repo.findAll();
    }

    public PickupRequest updateStatus(int id, String status) {
        PickupRequest request = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        request.setStatus(status);
        return repo.save(request);
    }

    public void deleteRequest(int id) {
        repo.deleteById(id);
    }
}
