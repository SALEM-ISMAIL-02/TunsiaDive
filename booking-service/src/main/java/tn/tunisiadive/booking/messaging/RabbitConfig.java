package tn.tunisiadive.booking.messaging;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String QUEUE = "booking.confirmed.queue";

    @Bean
    public Queue bookingQueue() {
        return new Queue(QUEUE);
    }
}
