package com.adour.riek.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

/*
 * @author {Open Class Programming}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 13/07/2026 - 16:00
 */
@Service
public class EmailServiceConfig {

    @Value("${brevo.api.url:https://brevo.com}")
    private String apiUrl;

    @Value("${brevo.api.key:}")
    private String apiKey;

    @Value("${brevo.sender.name}")
    private String senderName;

    @Value("${brevo.sender.email}")
    private String senderEmail;

    private final RestClient restClient = RestClient.create();

    @Async
    public void sendTicketNotification(String recipientEmail, String ticketNo, String title) {
        String subject = "Ticket Created: [" + ticketNo + "] " + title;
        String htmlContent = "<html>" +
                "<head>" +
                "  <link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">" +
                "  <link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>" +
                "  <link href=\"https://fonts.googleapis.com/css2?family=Quicksand:wght@400;600;700&display=swap\" rel=\"stylesheet\">" +
                "</head>" +
                "<body>" +
                "  <div style=\"font-family: 'Quicksand', sans-serif; line-height: 1.6; color: #333333; max-width: 500px; margin: 9px auto; border: 1px solid #e0e0e0; padding-left: 40px; padding-right: 40px; padding-top: 20px; border-radius: 5px;\">" +
                "    <h2 style=\"color: #32CD32; border-bottom: 2px solid #e0e0e0; padding-bottom: 3px; margin: 2px 0 5px 0;\">Ticket Created</h2>" +
                "    <p>Hello,</p>" +
                "    <p>New ticket has been created for you.</p>" +
                "    <table style=\"width: 100%; border-collapse: collapse; background-color: #f9f9f9; font-family: 'Quicksand', sans-serif;\">" +
                "      <tr>" +
                "        <td style=\"padding: 1px; font-weight: bold; width: 20%;\">Ticket Number</td>" +
                "        <td style=\"padding: 1px; font-weight: bold; width: 2%;\">:</td>" +
                "        <td style=\"padding: 1px; font-family: monospace; font-size: 14px;\">" + ticketNo + "</td>" +
                "      </tr>" +
                "      <tr>" +
                "        <td style=\"padding: 1px; font-weight: bold;\">Subject</td>" +
                "        <td style=\"padding: 1px; font-weight: bold; width: 2%;\">:</td>" +
                "        <td style=\"padding: 1px;\">" + title + "</td>" +
                "      </tr>" +
                "      <tr>" +
                "        <td style=\"padding: 1px; font-weight: bold;\">Status</td>" +
                "        <td style=\"padding: 1px; font-weight: bold; width: 2%;\">:</td>" +
                "        <td style=\"padding: 1px;\"><span style=\"background-color: #008000; color: white; padding: 3px 8px; border-radius: 3px; font-size: 12px; font-weight: bold;\">OPEN</span></td>" +
                "      </tr>" +
                "    </table>" +
                "    <p>We will approve your ticket shortly. We appreciate your patience during this process.</p>" +
                "    <p>Please do not hesitate to contact us if you have any questions.</p>" +
                "    <p style=\"font-size: 12px; color: #7f8c8d;\">Best regards,<br>" +
                "    <strong>IT Support Helpdesk</strong><br>" +
                "    RIEK Hub</p>" +
                "    <hr style=\"border: 0; border-top: 1px solid #e0e0e0; margin: 5px 0;\">" +
                "    <p style=\"font-size: 12px; color: #7f8c8d; text-align: center;\">This email is generated automatically. Please do not send a response to this email.</p>" +
                "  </div>" +
                "</body>" +
                "</html>";

        sendViaBrevo(recipientEmail, subject, htmlContent, "Ticket created email");
    }

    @Async
    public void sendCloseTicketNotification(String recipientEmail, String ticketNo, String title) {
        String subject = "Ticket Resolved: [" + ticketNo + "] " + title;
        String htmlContent = "<html>" +
                "<head>" +
                "  <link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">" +
                "  <link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>" +
                "  <link href=\"https://fonts.googleapis.com/css2?family=Quicksand:wght@400;600;700&display=swap\" rel=\"stylesheet\">" +
                "</head>" +
                "<body>" +
                "  <div style=\"font-family: 'Quicksand', sans-serif; line-height: 1.6; color: #333333; max-width: 500px; margin: 9px auto; border: 1px solid #e0e0e0; padding-left: 40px; padding-right: 40px; padding-top: 20px; border-radius: 5px;\">" +
                "    <h2 style=\"color: #32CD32; border-bottom: 2px solid #e0e0e0; padding-bottom: 3px; margin: 2px 0 5px 0;\">Ticket Resolved</h2>" +
                "    <p>Hello,</p>" +
                "    <p>We are writing to inform you that your IT support request has been successfully resolved and closed.</p>" +
                "    <table style=\"width: 100%; border-collapse: collapse; background-color: #f9f9f9; font-family: 'Quicksand', sans-serif;\">" +
                "      <tr>" +
                "        <td style=\"padding: 1px; font-weight: bold; width: 20%;\">Ticket Number</td>" +
                "        <td style=\"padding: 1px; font-weight: bold; width: 2%;\">:</td>" +
                "        <td style=\"padding: 1px; font-family: monospace; font-size: 14px;\">" + ticketNo + "</td>" +
                "      </tr>" +
                "      <tr>" +
                "        <td style=\"padding: 1px; font-weight: bold;\">Subject</td>" +
                "        <td style=\"padding: 1px; font-weight: bold; width: 2%;\">:</td>" +
                "        <td style=\"padding: 1px;\">" + title + "</td>" +
                "      </tr>" +
                "      <tr>" +
                "        <td style=\"padding: 1px; font-weight: bold;\">Status</td>" +
                "        <td style=\"padding: 1px; font-weight: bold; width: 2%;\">:</td>" +
                "        <td style=\"padding: 1px;\"><span style=\"background-color: #DC143C; color: white; padding: 3px 8px; border-radius: 3px; font-size: 12px; font-weight: bold;\">CLOSED</span></td>" +
                "      </tr>" +
                "    </table>" +
                "    <p>Thank you for your patience and cooperation while our team worked on this issue.</p>" +
                "    <p style=\"font-size: 12px; color: #7f8c8d;\">Best regards,<br>" +
                "    <strong>IT Support Helpdesk</strong><br>" +
                "    RIEK Hub</p>" +
                "    <hr style=\"border: 0; border-top: 1px solid #e0e0e0; margin: 5px 0;\">" +
                "    <p style=\"font-size: 12px; color: #7f8c8d; text-align: center;\">This email is generated automatically. Please do not send a response to this email.</p>" +
                "  </div>" +
                "</body>" +
                "</html>";

        sendViaBrevo(recipientEmail, subject, htmlContent, "Close ticket email");
    }

    private void sendViaBrevo(String recipientEmail, String subject, String htmlContent, String logContext) {
        try {
            Map<String, Object> body = Map.of(
                    "sender", Map.of("name", senderName, "email", senderEmail),
                    "to", List.of(Map.of("email", recipientEmail)),
                    "subject", subject,
                    "htmlContent", htmlContent
            );

            restClient.post()
                    .uri(apiUrl)
                    .header("api-key", apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .toBodilessEntity();

            System.out.println(logContext + " sent successfully to " + recipientEmail);
        } catch (Exception e) {
            System.err.println("Failed to send " + logContext + ": " + e.getMessage());
        }
    }
}
