package util;


import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class EmailUtil {
    public static boolean sendOtpEmail(String toEmail, String otp) {
        // ✅ Replace with your Gmail and app password
        final String fromEmail = "jayawardanadinuka999@gmail.com";
        final String password = "ecfhllgycjuzipmz";

        System.out.println("Preparing to send email...");

        // ✅ Set SMTP properties for Gmail
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true"); // Use STARTTLS (port 587)
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // ✅ Create mail session
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            System.out.println("Creating message...");

            // ✅ Compose the email
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("Password Reset OTP");
            message.setText("Your OTP for password reset is: " + otp);

            // ✅ Send the message
            Transport.send(message);

            System.out.println("OTP email sent successfully to " + toEmail);
            return true;
        } catch (MessagingException e) {
            System.err.println("Error while sending email:");
            e.printStackTrace(); // 👈 Important to get the error details
            return false;
        }
    }

}
