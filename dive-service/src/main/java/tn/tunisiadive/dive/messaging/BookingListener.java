package tn.tunisiadive.dive.messaging;

import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tn.tunisiadive.dive.service.IServicePassenger;
import tools.jackson.databind.ObjectMapper;

@Component
@AllArgsConstructor
public class BookingListener {
    private final IServicePassenger passengers;
    private final ObjectMapper mapper;

    @RabbitListener(queues = RabbitConfig.QUEUE)
    public void receive(String json) {
        BookingConfirmed message = mapper.readValue(json, BookingConfirmed.class);
        passengers.add(message);
    }
}
