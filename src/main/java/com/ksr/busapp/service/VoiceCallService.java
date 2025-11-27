package com.ksr.busapp.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Call;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;

@Service
public class VoiceCallService {

    @Value("${twilio.account_sid}")
    private String ACCOUNT_SID;

    @Value("${twilio.auth_token}")
    private String AUTH_TOKEN;

    @Value("${twilio.phone_number}")
    private String FROM_NUMBER;

    // The base URL of your backend (change to your deployed URL if not localhost)
    private final String BASE_URL = "http://localhost:8080";

    public boolean makeCall(String mobileNumber) {
        try {
            Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

            // Convert 10-digit to +91 format
            if (mobileNumber.length() == 10) {
                mobileNumber = "+91" + mobileNumber;
            }

            // Call Twilio endpoint serving dynamic TwiML
            Call.creator(
                    new PhoneNumber(mobileNumber),
                    new PhoneNumber(FROM_NUMBER),
                    new URI(BASE_URL + "/twilio/pickup")  // Dynamic TwiML endpoint
            ).create();

            System.out.println("📞 Voice call started to " + mobileNumber);
            return true;

        } catch (Exception e) {
            System.out.println("❌ Failed to make call: " + e.getMessage());
            return false;
        }
    }
}
