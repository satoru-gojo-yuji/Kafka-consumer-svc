package Consumer.com.example.Consumer_svc.service;



import Consumer.com.example.Consumer_svc.DTO.UserRegisteredEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @KafkaListener(
            topics = "user-registered",
            groupId = "notification-group"
    )
    public void consume(UserRegisteredEvent event) {

        log.info("Consumed event: {}", event);

        sendEmail(event);
    }

    private void sendEmail(UserRegisteredEvent event) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(fromEmail);

        message.setTo(event.email());

        message.setSubject("Welcome " + event.name());

        message.setText("""
                Hi %s,

                Your registration was successful.

                Welcome to our platform.
                """
                .formatted(event.name()));

        mailSender.send(message);

        log.info("Email sent to: {}", event.email());
    }
}
