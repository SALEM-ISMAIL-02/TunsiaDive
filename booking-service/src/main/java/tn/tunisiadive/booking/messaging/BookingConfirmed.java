package tn.tunisiadive.booking.messaging;

import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingConfirmed implements Serializable {
    private int bookingId;
    private int diverId;
    private int sessionId;
    private String fullName;
    private String certification;
}
