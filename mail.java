package com.example;

import java.util.*;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class mail {
    public void main2(String container[], boolean verify, Scanner scan) {
        
        int code = ( int )( Math.random( ) * 9999 ) + ( 1000 );   // Give us a code between 1000 and 9999.

        String email = container[1];  String pass = container[2];
        String dest = container[1];   
        
        String ass = "Please verify your devices\n\n";
        String mens = "🢡 Glad to see you again! \n\n" + "Your verification code is 🢡 " + ( code ) + "\n\n"; 

        // SMTP configuration ↓ ↓ ↓ 
            Properties properties = new Properties();
                properties.put("mail.smtp.host", "smtp.gmail.com");
                properties.put("mail.smtp.port", "465");
                properties.put("mail.smtp.auth", "true");
                properties.put("mail.smtp.ssl.enable", "true");

            Session session = Session.getInstance(properties, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() { return new PasswordAuthentication(email, pass); }
            });

        try {

        // Mensage sender ↓ ↓ ↓
            MimeMessage mensage = new MimeMessage(session);
            mensage.setFrom(new InternetAddress(email));
            mensage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(dest));
            mensage.setSubject(ass, "UTF-8");
            mensage.setText(mens, "UTF-8");

            Transport.send(mensage); System.out.println("Email was sent successfully!");

        
        // Verification Code ↓ ↓ ↓
        int k = 0;

        while(k != 3) {

            System.out.print("Enter de verification code > "); int code2 = scan.nextInt();
            scan.nextLine(); 

            if(code2 == code) {   
                System.out.println("Successfull! Code has been verified");
                verify = true;
                k = 3;
            } 
            else {
                System.out.println("Error! You got it wrong");
                verify = false;
                k++;
            }    
        }

        } catch (MessagingException e) {

            System.out.println("Error, email wasnt send!"); 
            e.printStackTrace();    // Error catcher!
        }
    }
}
