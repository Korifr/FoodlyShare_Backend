package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.model.User;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;




@Service
@Transactional
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    @Autowired
    private JavaMailSender mailSender;

    @Value("${app.base-url}")
    private String baseUrl;

    @Value("${app.mail.from}")
    private String fromEmail;

    /**
     * Envoie un email de réinitialisation de mot de passe
     */
    public void sendPasswordResetEmail(User user, String token) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(user.getEmail());
            helper.setSubject("Réinitialisation de votre mot de passe - FoodlyShare");
            helper.setFrom(fromEmail);

            String resetUrl = generateResetUrl(token);
            String htmlContent = buildPasswordResetEmailHtml(user, resetUrl);

            helper.setText(htmlContent, true);

            mailSender.send(message);

            logger.info("Email de réinitialisation envoyé à l'utilisateur: {}", user.getEmail());

        } catch (MessagingException e) {
            logger.error("Erreur lors de l'envoi de l'email de réinitialisation pour l'utilisateur: {}", user.getEmail(), e);
            throw new RuntimeException("Impossible d'envoyer l'email de réinitialisation", e);
        }
    }

    /**
     * Envoie un email de confirmation après réinitialisation
     */
    public void sendPasswordResetConfirmationEmail(User user) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(user.getEmail());
            helper.setSubject("Mot de passe réinitialisé avec succès - FoodlyShare");
            helper.setFrom(fromEmail);

            String htmlContent = buildPasswordResetConfirmationHtml(user);
            helper.setText(htmlContent, true);

            mailSender.send(message);

            logger.info("Email de confirmation de réinitialisation envoyé à l'utilisateur: {}", user.getEmail());

        } catch (MessagingException e) {
            logger.error("Erreur lors de l'envoi de l'email de confirmation pour l'utilisateur: {}", user.getEmail(), e);
            // Ne pas faire échouer le processus si l'email de confirmation ne peut pas être envoyé
        }
    }

    /**
     * Envoie un email de confirmation de compte
     */
    public void sendAccountConfirmationEmail(User user, String token) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(user.getEmail());
            helper.setSubject("Confirmation de compte - FoodlyShare");
            helper.setFrom(fromEmail);

            String activationUrl = generateActivationUrl(token);
            String htmlContent = buildAccountConfirmationHtml(user, activationUrl);
            helper.setText(htmlContent, true);

            mailSender.send(message);

            logger.info("Email de confirmation de compte envoyé à l'utilisateur: {}", user.getEmail());

        } catch (MessagingException e) {
            logger.error("Erreur lors de l'envoi de l'email de confirmation pour l'utilisateur: {}", user.getEmail(), e);
            // Ne pas faire échouer le processus si l'email de confirmation ne peut pas etre envoyé
        }
    }

    /**
     * Envoie un email de confirmation après activation de compte
     */
    public void sendActivationSuccessEmail(User user) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(user.getEmail());
            helper.setSubject("Votre compte FoodlyShare est activé ✅");
            helper.setFrom(fromEmail);

            String htmlContent = buildActivationSuccessHtml(user);
            helper.setText(htmlContent, true);

            mailSender.send(message);

            logger.info("Email de confirmation d'activation envoyé à l'utilisateur: {}", user.getEmail());

        } catch (MessagingException e) {
            logger.error("Erreur lors de l'envoi de l'email de confirmation d'activation pour l'utilisateur: {}", user.getEmail(), e);
            // Ne pas faire échouer le processus si l'email ne peut pas être envoyé
        }
    }

    /**
     * Génère l'URL de réinitialisation
     */
    private String generateResetUrl(String token) {
        return baseUrl + "/reset-password?token=" + token;
    }

    private String generateActivationUrl(String token) {
        return baseUrl + "/activate?token=" + token;
    }

    /**
     * Construit le contenu HTML de l'email de réinitialisation
     */
    private String buildPasswordResetEmailHtml(User user, String resetUrl) {
        return """
            <!DOCTYPE html>
            <html lang="fr">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Réinitialisation de mot de passe</title>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        line-height: 1.6;
                        color: #333;
                        max-width: 600px;
                        margin: 0 auto;
                        padding: 20px;
                    }
                    .header {
                        text-align: center;
                        background-color: #ff8000;
                        color: white;
                        padding: 20px;
                        border-radius: 10px 10px 0 0;
                    }
                    .content {
                        background-color: #f9f9f9;
                        padding: 30px;
                        border-radius: 0 0 10px 10px;
                    }
                    .button {
                        display: inline-block;
                        background-color: #ff8000;
                        color: white !important;
                        padding: 12px 25px;
                        text-decoration: none;
                        border-radius: 5px;
                        font-weight: bold;
                        margin: 20px 0;
                    }
                    .button:hover {
                        background-color: #e67300;
                    }
                    .warning {
                        background-color: #fff4e5;
                        border: 1px solid #ffd9b3;
                        color: #856404;
                        padding: 15px;
                        border-radius: 5px;
                        margin: 20px 0;
                    }
                    .footer {
                        text-align: center;
                        margin-top: 30px;
                        font-size: 12px;
                        color: #666;
                    }
                </style>
            </head>
            <body>
                <div class="header">
                    <h1>FoodlyShare</h1>
                    <h2>Réinitialisation de mot de passe</h2>
                </div>
                <div class="content">
                    <p>Bonjour <strong>%s</strong>,</p>
                    
                    <p>Vous avez demandé une réinitialisation de votre mot de passe pour votre compte FoodlyShare.</p>
                    
                    <p>Cliquez sur le bouton ci-dessous pour créer un nouveau mot de passe :</p>
                    
                    <div style="text-align: center;">
                        <a href="%s" class="button">Réinitialiser mon mot de passe</a>
                    </div>
                    
                    <div class="warning">
                        <strong>⚠️ Important :</strong>
                        <ul>
                            <li>Ce lien expire dans 24 heures</li>
                            <li>Il ne peut être utilisé qu'une seule fois</li>
                            <li>Si vous n'avez pas demandé cette réinitialisation, ignorez ce message</li>
                        </ul>
                    </div>
                    
                    <p>Si le bouton ne fonctionne pas, copiez et collez ce lien dans votre navigateur :</p>
                    <p style="word-break: break-all; background-color: #f1f1f1; padding: 10px; border-radius: 3px;">
                        %s
                    </p>
                    
                    <p>Cordialement,<br>L'équipe FoodlyShare</p>
                </div>
                <div class="footer">
                    <p>Cet email a été envoyé automatiquement, merci de ne pas y répondre.</p>
                    <p>© 2025 FoodlyShare. Tous droits réservés.</p>
                </div>
            </body>
            </html>
            """.formatted(user.getUsername(), resetUrl, resetUrl);
    }

    /**
     * Construit le contenu HTML de l'email de confirmation de mot de passe
     */
    private String buildPasswordResetConfirmationHtml(User user) {
        return """
            <!DOCTYPE html>
            <html lang="fr">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Mot de passe réinitialisé</title>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        line-height: 1.6;
                        color: #333;
                        max-width: 600px;
                        margin: 0 auto;
                        padding: 20px;
                    }
                    .header {
                        text-align: center;
                        background-color: #ff8000;
                        color: white;
                        padding: 20px;
                        border-radius: 10px 10px 0 0;
                    }
                    .content {
                        background-color: #f9f9f9;
                        padding: 30px;
                        border-radius: 0 0 10px 10px;
                    }
                    .success {
                        background-color: #fff4e5;
                        border: 1px solid #ffd9b3;
                        color: #995c00;
                        padding: 15px;
                        border-radius: 5px;
                        margin: 20px 0;
                        text-align: center;
                    }
                    .footer {
                        text-align: center;
                        margin-top: 30px;
                        font-size: 12px;
                        color: #666;
                    }
                </style>
            </head>
            <body>
                <div class="header">
                    <h1>FoodlyShare</h1>
                    <h2>Confirmation de réinitialisation</h2>
                </div>
                <div class="content">
                    <p>Bonjour <strong>%s</strong>,</p>
                    
                    <div class="success">
                        <strong>✅ Votre mot de passe a été réinitialisé avec succès !</strong>
                    </div>
                    
                    <p>Votre mot de passe FoodlyShare a été modifié avec succès. Vous pouvez maintenant vous connecter avec votre nouveau mot de passe.</p>
                    
                    <p><strong>Si vous n'êtes pas à l'origine de cette modification</strong>, contactez immédiatement notre support client.</p>
                    
                    <p>Cordialement,<br>L'équipe FoodlyShare</p>
                </div>
                <div class="footer">
                    <p>Cet email a été envoyé automatiquement, merci de ne pas y répondre.</p>
                    <p>© 2025 FoodlyShare. Tous droits réservés.</p>
                </div>
            </body>
            </html>
            """.formatted(user.getUsername());
    }

    /**
     * Construit le contenu HTML de l'email de confirmation de compte
     */
    private String buildAccountConfirmationHtml(User user, String activationUrl) {
        return """
        <!DOCTYPE html>
        <html lang="fr">
        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Activation de compte</title>
            <style>
                body {
                    font-family: Arial, sans-serif;
                    line-height: 1.6;
                    color: #333;
                    max-width: 600px;
                    margin: 0 auto;
                    padding: 20px;
                }
                .header {
                    text-align: center;
                    background-color: #ff8000;
                    color: white;
                    padding: 20px;
                    border-radius: 10px 10px 0 0;
                }
                .content {
                    background-color: #f9f9f9;
                    padding: 30px;
                    border-radius: 0 0 10px 10px;
                }
                .button {
                    display: inline-block;
                    background-color: #ff8000;
                    color: white !important;
                    padding: 12px 25px;
                    text-decoration: none;
                    border-radius: 5px;
                    font-weight: bold;
                    margin: 20px 0;
                }
                .button:hover {
                    background-color: #e67300;
                }
                .footer {
                    text-align: center;
                    margin-top: 30px;
                    font-size: 12px;
                    color: #666;
                }
            </style>
        </head>
        <body>
            <div class="header">
                <h1>FoodlyShare</h1>
                <h2>Activation de votre compte</h2>
            </div>
            <div class="content">
                <p>Bonjour <strong>%s</strong>,</p>

                <p>Merci de vous être inscrit sur <strong>FoodlyShare</strong> 🎉</p>

                <p>Pour finaliser votre inscription et activer votre compte, veuillez cliquer sur le bouton ci-dessous :</p>

                <div style="text-align: center;">
                    <a href="%s" class="button">✅ Activer mon compte</a>
                </div>

                <p>Si le bouton ne fonctionne pas, copiez et collez ce lien dans votre navigateur :</p>
                <p style="word-break: break-all; background-color: #f1f1f1; padding: 10px; border-radius: 3px;">
                    %s
                </p>

                <p>Cordialement,<br>L'équipe FoodlyShare</p>
            </div>
            <div class="footer">
                <p>Cet email a été envoyé automatiquement, merci de ne pas y répondre.</p>
                <p>© 2025 FoodlyShare. Tous droits réservés.</p>
            </div>
        </body>
        </html>
            """.formatted(user.getUsername(), activationUrl, activationUrl);
    }

    /**
     * Construit le contenu HTML de l'email de confirmation après activation de compte
     */
    private String buildActivationSuccessHtml(User user) {
        return """
    <!DOCTYPE html>
    <html lang="fr">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Compte activé</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                line-height: 1.6;
                color: #333;
                max-width: 600px;
                margin: 0 auto;
                padding: 20px;
            }
            .header {
                text-align: center;
                background-color: #28a745;
                color: white;
                padding: 20px;
                border-radius: 10px 10px 0 0;
            }
            .content {
                background-color: #f9f9f9;
                padding: 30px;
                border-radius: 0 0 10px 10px;
            }
            .success {
                background-color: #e6ffed;
                border: 1px solid #a6f3b6;
                color: #155724;
                padding: 15px;
                border-radius: 5px;
                margin: 20px 0;
                text-align: center;
                font-weight: bold;
            }
            .footer {
                text-align: center;
                margin-top: 30px;
                font-size: 12px;
                color: #666;
            }
        </style>
    </head>
    <body>
        <div class="header">
            <h1>FoodlyShare</h1>
            <h2>Compte activé avec succès !</h2>
        </div>
        <div class="content">
            <p>Bonjour <strong>%s</strong>,</p>

            <div class="success">
                ✅ Votre compte FoodlyShare a été activé avec succès !
            </div>

            <p>Vous pouvez maintenant vous connecter et profiter de toutes les fonctionnalités de notre plateforme.</p>

            <p>Si vous n'êtes pas à l'origine de cette activation, contactez immédiatement notre support.</p>

            <p>Cordialement,<br>L'équipe FoodlyShare</p>
        </div>
        <div class="footer">
            <p>Cet email a été envoyé automatiquement, merci de ne pas y répondre.</p>
            <p>© 2025 FoodlyShare. Tous droits réservés.</p>
        </div>
    </body>
    </html>
    """.formatted(user.getUsername());
    }

    public void sendBugReportEmail(User user, String subject, String messageContent) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(fromEmail);
            helper.setSubject("Bug report - " + subject);
            helper.setFrom(user.getEmail());

            String htmlContent = """
            <html>
            <body>
                <h2>🐞 Nouveau bug signalé</h2>
                <p><strong>Utilisateur :</strong> %s (%s)</p>
                <p><strong>Sujet :</strong> %s</p>
                <p><strong>Message :</strong></p>
                <p style="white-space: pre-line; background:#f5f5f5; padding:10px; border-radius:5px;">
                    %s
                </p>
                <hr/>
                <p style="font-size:12px; color:gray;">Email généré automatiquement via FoodlyShare</p>
            </body>
            </html>
        """.formatted(user.getUsername(), user.getEmail(), subject, messageContent);

            helper.setText(htmlContent, true);

            mailSender.send(message);

            logger.info("Bug report envoyé par {} ({})", user.getUsername(), user.getEmail());
        } catch (MessagingException e) {
            logger.error("Erreur lors de l'envoi du bug report par {} ({})", user.getUsername(), user.getEmail(), e);
            throw new RuntimeException("Impossible d'envoyer le bug report", e);
        }
    }

}
