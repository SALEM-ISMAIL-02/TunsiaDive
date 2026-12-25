package tn.tunisiadive.booking.messaging;

import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import tn.tunisiadive.booking.entities.Booking;
import tools.jackson.databind.ObjectMapper;

@Component
@AllArgsConstructor
public class BookingProducer {
    private final RabbitTemplate rabbit;
    private final ObjectMapper mapper;

    public void publish(Booking booking) {
        BookingConfirmed message = new BookingConfirmed();
        message.setBookingId(booking.getId());
        message.setSessionId(booking.getSessionId());
        message.setDiverId(booking.getDiver().getId());
        message.setFullName(booking.getDiver().getFullName());
        message.setCertification(booking.getDiver().getCertification());

        // Le texte JSON évite de partager les classes Java entre les deux projets.
        rabbit.convertAndSend(RabbitConfig.QUEUE, mapper.writeValueAsString(message));
    }
}
