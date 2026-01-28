package entity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "buildings")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class BuildingEntity extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String code;

    private String address;

    @Column(name = "num_floors")
    private Integer numFloors;

    @Column(name = "apartments_per_floor_1br")
    private Integer apartmentsPerFloor1Br;

    @Column(name = "apartments_per_floor_2br")
    private Integer apartmentsPerFloor2Br;

    @Column(name = "apartments_per_floor_3br")
    private Integer apartmentsPerFloor3Br;

    @Column(name = "apartments_generated")
    private Boolean apartmentsGenerated = false;
}


