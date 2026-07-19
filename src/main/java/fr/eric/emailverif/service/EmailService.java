package fr.eric.emailverif.service;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender mailSender;

    public void sendVerificationEmail(String to, String link) {
        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper messageHelper = new MimeMessageHelper(message, true);
            messageHelper.setTo(to);
            messageHelper.setSubject("Activation de votre compte");
            String emailMessage = """
                    <h2>Bienvenue 👋</h2>
                        <p>Merci pour votre inscription.</p>
                        <p>Cliquez sur le bouton ci-dessous pour activer votre compte :</p>
                        <a href="%s" style="
                            padding:10px 20px;
                            background-color:#4CAF50;
                            color:white;
                            text-decoration:none;">
                            Activer mon compte
                        </a>
                    """.formatted(link);
            messageHelper.setText(emailMessage, true);
            mailSender.send(message);
        }
        catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur envoi email : " + e.getMessage());
        }
    }
}
