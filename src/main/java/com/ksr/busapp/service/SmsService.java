package com.ksr.busapp.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    @Value("${twilio.account_sid}")
    private String ACCOUNT_SID;

    @Value("${twilio.auth_token}")
    private String AUTH_TOKEN;

    @Value("${twilio.phone_number}")
    private String FROM_NUMBER;

    public boolean sendSms(String mobileNumber, String messageBody) {
        try {
            Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

            // Convert 10-digit number to +91 format
            if (mobileNumber.length() == 10) {
                mobileNumber = "+91" + mobileNumber;
            }

            Message.creator(
                    new PhoneNumber(mobileNumber),
                    new PhoneNumber(FROM_NUMBER),
                    messageBody
            ).create();

            System.out.println("✅ SMS sent successfully to: " + mobileNumber);
            return true;

        } catch (Exception e) {
            System.out.println("❌ Failed to send SMS: " + e.getMessage());
            return false;
        }
    }
}
