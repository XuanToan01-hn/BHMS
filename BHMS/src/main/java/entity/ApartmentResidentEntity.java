package entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "apartment_residents",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"apartment_id", "is_owner"})
        }
)
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class ApartmentResidentEntity extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "apartment_id", nullable = false)
    private ApartmentEntity apartment;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "is_owner")
    private Boolean isOwner = false;

    @Column(name = "id_card_number")
    private String idCardNumber;

    @Column(name = "contract_details", columnDefinition = "TEXT")
    private String contractDetails;

    @Column(name = "ownership_certificate")
    private String ownershipCertificate;

    @Column(name = "legal_docs", columnDefinition = "JSON")
    private String legalDocs;

    private String note;

    @Column(name = "assigned_at")
    private LocalDateTime assignedAt;
}
