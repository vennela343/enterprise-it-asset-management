package com.company.enterpriseitassetmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendAssetAssignedMail(String toEmail,
                                      String assetName,
                                      String assetType,
                                      String serialNumber,
                                      String status) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject("Asset Assignment Notification");

        message.setText(
                "Hello,\n\n" +
                        "An IT Asset has been assigned to you.\n\n" +
                        "Asset Name : " + assetName + "\n" +
                        "Asset Type : " + assetType + "\n" +
                        "Serial Number : " + serialNumber + "\n" +
                        "Status : " + status + "\n\n" +
                        "Regards,\n" +
                        "IT Department"
        );

        mailSender.send(message);
    }
}