package com.ems.util;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class EmailUtil {
    
    private static final String SMTP_HOST = "smtp.gmail.com";
    private static final String SMTP_PORT = "587";
    private static final String EMAIL_FROM = "your_email@gmail.com";
    private static final String EMAIL_PASSWORD = "your_email_password";
    
    // Send email notification to employee
    public static void sendEmployeeNotification(String toEmail, String subject, String message) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORT);
        
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(EMAIL_FROM, EMAIL_PASSWORD);
            }
        });
        
        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(EMAIL_FROM));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            msg.setSubject(subject);
            msg.setText(message);
            
            Transport.send(msg);
            System.out.println("Email sent successfully to: " + toEmail);
        } catch (MessagingException e) {
            e.printStackTrace();
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
    
    // Send notification for employee record creation
    public static void sendRecordCreationNotification(String employeeEmail, String employeeName) {
        String subject = "Welcome to Employee Management System - Account Created";
        String message = "Dear " + employeeName + ",\n\n" +
                        "Your employee record has been successfully created in our system.\n\n" +
                        "You can now log in to view your profile and access employee information.\n\n" +
                        "Username: " + employeeName.split(" ")[0].toLowerCase() + "\n" +
                        "Please contact your administrator if you need help with your password.\n\n" +
                        "Best regards,\n" +
                        "HR Department";
        
        sendEmployeeNotification(employeeEmail, subject, message);
    }
    
    // Send notification for employee record update
    public static void sendRecordUpdateNotification(String employeeEmail, String employeeName, String updatedFields) {
        String subject = "Employee Record Updated - Employee Management System";
        String message = "Dear " + employeeName + ",\n\n" +
                        "Your employee record has been updated in our system.\n\n" +
                        "Updated fields: " + updatedFields + "\n\n" +
                        "You can log in to view your updated profile.\n\n" +
                        "Best regards,\n" +
                        "HR Department";
        
        sendEmployeeNotification(employeeEmail, subject, message);
    }
}