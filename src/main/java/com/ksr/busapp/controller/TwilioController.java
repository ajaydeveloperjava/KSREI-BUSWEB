package com.ksr.busapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TwilioController {

    @GetMapping(value = "/twilio/pickup", produces = "application/xml")
    public String pickupVoice() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
                "<Response>" +
                "<Say voice=\"alice\" language=\"en-US\">" +
                "You have received a pickup request. Please check your SMS messages." +
                "</Say>" +
                "</Response>";
    }
}
