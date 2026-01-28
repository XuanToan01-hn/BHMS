package entity;
import enums.ApartmentStatus;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(
        name = "apartments",
        uniqueConstraints = @UniqueConstraint(columnNames = {"building_id", "code"})
)
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class ApartmentEntity extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "building_id", nullable = false)
    private BuildingEntity building;

    @Column(nullable = false)
    private String code;

    @Column(name = "floor_number")
    private Integer floorNumber;

    @Column(name = "bedroom_count")
    private Integer bedroomCount;

    @Enumerated(EnumType.STRING)
    private ApartmentStatus status;

    private String notes;
}
