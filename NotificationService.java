package com.dev.project.dev.project;


import com.sun.jdi.connect.Transport;
import lombok.RequiredArgsConstructor;
import org.aspectj.bridge.Message;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.sound.midi.MidiMessage;
import java.net.Authenticator;
import java.net.PasswordAuthentication;
import java.util.Properties;

@Service
@RequiredArgsConstructor

public class NotificationService {

    @Autowired
    private EmailLogRepositry logRepo;

    //@Autowired
    //private JavaMailSender javaMailSender;

    //public String sendEmail(EmailLogDTO log){

      //  boolean sentStatus=false;
        //try {
          //  MimeMessage message=emailSender.createMimeMessage();
            //MimeMessageHelper helper=new MimeMessageHelper (message,true);
            //helper.setTo(log.getRecipiebtEmail());
            //helper.setSubject(log.getSubject());
            //helper.setText(log.getBody(),true);
           // emailSender=send(message);
            //sentStatus=true;
        //}
        //catch (Exception e) {
          //  sentStatus=false;

        //}
        //EmailLog email=new EmailLogDTO();
        //logRepo.save(log);

        //return sentStatus?"Email Sent Successfully":"Email Sending Failed";
    //}

    public void setEmail(EmailLogDTO) {
    final String fromEmail = "devnaik849@gmail.com";
    final String password = "dev@1234";

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");


        Session session = Session.getInstance(props, new javax.mail.Authenticator() {

            protected PasswordAuthentication getPasswordAuthentication getpasswordAunthication() {
                return new PasswordAuthentication(fromEmail,password);
            }
        }
    } );


        try {
        Message msg = new MimeMesage(session);
        msg.setFrom(new InternetAddress(FromEmail));
        msg.setRecipent(Message.RecipientType.TO, InternetAdress.parse(dto.getRecipientEmail()));
        msg.setText(dto.getBody());

        Transport.send(msg);
        System.out.println("Email Sent to " + dto.getRecipientEmail());

    }catch (MessageingException e) {

            throw new RuntimeException("Failed to send email",e);

    }

}
