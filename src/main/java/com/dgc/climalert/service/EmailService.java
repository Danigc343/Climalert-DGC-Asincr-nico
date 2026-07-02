package com.dgc.climalert.service;

import com.sendgrid.*;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.*;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import java.io.IOException;

@Service
public class EmailService {

    @Value("${SENDGRID_API_KEY}")
    private String apiKey;

    public void enviarAlerta(String detalleClima) {
        Email from = new Email("jalabrawl004@gmail.com");
        String subject = "Alerta";
        Email to = new Email("dgarciacollado@frba.utn.edu.ar");
        Content content = new Content("text/plain", detalleClima);

        Mail mail = new Mail(from, subject, to, content);
        SendGrid sg = new SendGrid(apiKey);

        Request request = new Request();
        try {
            request.setMethod(Method.POST);
            request.setEndpoint("mail/send");
            request.setBody(mail.build());

            Response response = sg.api(request);

            if (response.getStatusCode() >= 200 && response.getStatusCode() < 300) {
                System.out.println("Correo enviado exitosamente. Código: " + response.getStatusCode());
            } else {
                System.err.println("[Error SendGrid] Código de respuesta: " + response.getStatusCode());
            }
        } catch (IOException e) {
            System.err.println("[Error Email] No se pudo despachar el correo: " + e.getMessage());
        }
    }
}