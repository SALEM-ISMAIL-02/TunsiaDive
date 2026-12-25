package tn.tunisiadive.dive.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Passenger {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int bookingId;
    private int diverId;
    private String fullName;
    private String certification;

    @ManyToOne
    private DiveSession session;
}
