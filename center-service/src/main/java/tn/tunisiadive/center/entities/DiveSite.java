package tn.tunisiadive.center.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class DiveSite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private int maxDepth;
    private String difficulty;

    @ManyToOne
    private DivingCenter center;
}
